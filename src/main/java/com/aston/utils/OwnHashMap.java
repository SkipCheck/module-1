package com.aston.utils;

import java.util.Objects;

/**
 * Реализация интерфейса Map на основе хеш-таблицы с цепочками для разрешения коллизий
 *
 * @param <K> - тип ключей
 * @param <V> - тип значний
 */

public class OwnHashMap<K, V> implements Map<K, V> {
    private static final int DEFAULT_CAPACITY = 1 << 4;
    private static final float DEFAULT_LOAD_FACTOR = 0.75f;

    private Bucket<K, V>[] buckets;
    private int size;
    private int capacity;
    private final float loadFactor;

    public OwnHashMap() {
        this(DEFAULT_CAPACITY, DEFAULT_LOAD_FACTOR);
    }

    public OwnHashMap(int capacity) {
        this(capacity, DEFAULT_LOAD_FACTOR);
    }

    public OwnHashMap(int capacity, float loadFactor) {
        this.capacity = capacity;
        this.loadFactor = loadFactor;
        this.buckets = new Bucket[capacity];
    }

    /**
     * Возвращает значение по ключу.
     *
     * @param key - принимает ключ для поиска
     * @return value - возвращает значение, если ключ найден
     */
    @Override
    public V get(K key) {
        int index = getIndex(key);
        Bucket<K, V> current = buckets[index];

        while (current != null) {
            if (Objects.equals(current.key, key)) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    /**
     * Добавляет или обновляет пару ключ - значение
     * При обновлении возвращает старое значение (сделано для удобства)
     *
     * @param key - принимает ключ
     * @return value - возвращает значение
     */
    @Override
    public V put(K key, V value) {
        if (size >= capacity * loadFactor) {
            resize();
        }

        int index = getIndex(key);
        Bucket<K, V> current = buckets[index];

        // проверяем сущстование ключа
        while (current != null) {
            if (Objects.equals(current.key, key)) {
                V oldValue = current.value;
                current.value = value;
                return oldValue;
            }
            current = current.next;
        }

        // добавляем новый элемент
        buckets[index] = new Bucket<>(key, value, buckets[index]);
        size++;
        return null;
    }

    private void resize() {
        int newCapacity = capacity * 2;
        Bucket<K, V>[] newBuckets = new Bucket[newCapacity];

        for (int i = 0; i < capacity; i++) {
            Bucket<K, V> current = buckets[i];
            while (current != null) {
                Bucket<K, V> next = current.next;

                int newIndex = getIndex(current.key, newCapacity);

                current.next = newBuckets[newIndex];
                newBuckets[newIndex] = current;

                current = next;
            }
        }

        this.buckets = newBuckets;
        this.capacity = newCapacity;
    }

    /**
     * Удаляет пару ключ-значение.
     *
     * @param key - принимает ключ для удаления
     * @return value - возвращает удаленное значение, если ключ не найден (сделанно для удобства)
     */
    @Override
    public V remove(K key) {
        int index = getIndex(key);
        Bucket<K, V> current = buckets[index];
        Bucket<K, V> prev = null;

        while (current != null) {
            if (Objects.equals(current.key, key)) {
                if (prev == null) {
                    buckets[index] = current.next;
                } else {
                    prev.next = current.next;
                }
                size--;
                return current.value;
            }
            prev = current;
            current = current.next;
        }

        return null;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    private int getIndex(K key) {
        return getIndex(key, capacity);
    }

    private int getIndex(K key, int arrayLength) {
        if (key == null) {
            return 0;
        }
        return Math.abs(key.hashCode()) % arrayLength;
    }

    private static class Bucket<K, V> {
        final K key;
        V value;
        Bucket<K, V> next;

        public Bucket(K key, V value, Bucket<K, V> next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }
}