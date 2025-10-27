package leecode.l_146;

import java.util.HashMap;
import java.util.Map;

public class LRUCache {

    class DLinkNode {
        private int key;
        private int value;
        private DLinkNode prev;
        private DLinkNode next;

        public DLinkNode() {
        }

        public DLinkNode(int _key, int _value) {
            key = _key;
            value = _value;
        }
    }

    private int capacity;
    private int size;
    //hash表
    private Map<Integer, DLinkNode> map = new HashMap<>();
    //伪头节点和伪尾节点
    private DLinkNode head, tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.size = 0;
        head = new DLinkNode();
        tail = new DLinkNode();
        head.next = tail;
        tail.prev = head;
    }

    private void removeNode(DLinkNode node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void addToHead(DLinkNode node) {
        node.prev = head;
        node.next = head.next;
        head.next.prev = node;
        head.next = node;
    }

    private void moveToHead(DLinkNode node) {
        removeNode(node);
        addToHead(node);
    }

    public int get(int key) {
        DLinkNode node = map.get(key);
        //如果hash表不存在 返回-1
        if (node == null) return -1;
        //hash表存在 需要移到头部
        moveToHead(node);
        return node.value;
    }

    public DLinkNode removeTail() {
        DLinkNode res = tail.prev;
        removeNode(res);
        return res;
    }

    public void put(int key, int value) {
        DLinkNode node = map.get(key);
        if (node == null) {
            //如果node节点不存在hash表里 创建节点 直接移动到头节点;
            DLinkNode newNode = new DLinkNode(key, value);
            map.put(key, newNode);
            addToHead(newNode);
            size++;
            if (size > capacity) {
                //删除最后一个节点
                DLinkNode tailNode = removeTail();
                map.remove(tailNode.key);
                size--;
            }
        } else {
            node.value = value;
            moveToHead(node);
        }
    }

}
