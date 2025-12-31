package data_structures;

import java.util.HashMap;
import java.util.Map;

public class LRUCache {

	private class Node {
		int key;
		int value;
		Node prev;
		Node next;

		Node(int key, int value) {
			this.key = key;
			this.value = value;
		}
	}

	private final int capacity;
	private final Map<Integer, Node> cache;
	private final Node head;
	private final Node tail;

	public LRUCache(int capacity) {
		this.capacity = capacity;
		this.cache = new HashMap<>();

		// Dummy head and tail
		head = new Node(0, 0);
		tail = new Node(0, 0);
		head.next = tail;
		tail.prev = head;
	}

	public synchronized int get(int key) {
		Node node = cache.get(key);
		if (node == null) {
			return -1;
		}

		moveToHead(node);
		return node.value;
	}

	public synchronized void put(int key, int value) {
		Node node = cache.get(key);

		if (node != null) {
			node.value = value;
			moveToHead(node);
			return;
		}

		if (cache.size() >= capacity) {
			Node lru = removeTail();
			cache.remove(lru.key);
		}

		Node newNode = new Node(key, value);
		cache.put(key, newNode);
		addToHead(newNode);
	}

	private void addToHead(Node node) {
		node.prev = head;
		node.next = head.next;

		head.next.prev = node;
		head.next = node;
	}

	private void removeNode(Node node) {
		node.prev.next = node.next;
		node.next.prev = node.prev;
	}

	private void moveToHead(Node node) {
		removeNode(node);
		addToHead(node);
	}

	private Node removeTail() {
		Node lru = tail.prev;
		removeNode(lru);
		return lru;
	}

	// Demo
	public static void main(String[] args) {
		LRUCache cache = new LRUCache(2);

		cache.put(1, 10);
		cache.put(2, 20);
		System.out.println(cache.get(1)); // 10

		cache.put(3, 30); // evicts key 2
		System.out.println(cache.get(2)); // -1

		cache.put(4, 40); // evicts key 1
		System.out.println(cache.get(1)); // -1
		System.out.println(cache.get(3)); // 30
		System.out.println(cache.get(4)); // 40
	}
}
