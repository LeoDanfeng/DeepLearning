package struct.map;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MyNode<K extends Comparable<K>, V> {

    public static final boolean RED = false;
    public static final boolean BLACK = true;
    public static final MyNode<?, ?> NIL;

    static {
        NIL = new MyNode<>(null, null, BLACK);
    }

    private K key;
    private V value;
    private MyNode<K, V> left;
    private MyNode<K, V> right;
    private MyNode<K, V> parent;
    private boolean color;

    public MyNode(K key, V value) {
        this.key = key;
        this.value = value;
        @SuppressWarnings("unchecked")
        MyNode<K, V> nil = (MyNode<K, V>) MyNode.NIL;
        this.left = nil;
        this.right = nil;
        this.color = RED;
    }

    public MyNode(K key, V value, boolean color) {
        this(key, value);
        this.color = color;
    }

    public boolean isRed() {
        return color == RED;
    }

    public boolean isBlack() {
        return color == BLACK;
    }

    public void setRed() {
        color = RED;
    }

    public void setBlack() {
        color = BLACK;
    }
    public void flipColor() {
        color = !color;
    }

    // 自定义 hashCode 方法，只考虑基本属性，避免递归
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((key == null) ? 0 : key.hashCode());
        result = prime * result + ((value == null) ? 0 : value.hashCode());
        result = prime * result + (color ? 1231 : 1237);
        return result;
    }

    // 自定义 equals 方法，只考虑基本属性，避免递归
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;
        MyNode<?, ?> other = (MyNode<?, ?>) obj;
        if (key == null) {
            if (other.key != null) return false;
        } else if (!key.equals(other.key)) return false;
        if (value == null) {
            if (other.value != null) return false;
        } else if (!value.equals(other.value)) return false;
        if (color != other.color) return false;
        return true;
    }

    @Override
    public String toString() {
        return "EzNode [key=" + key + ", value=" + value + ", color=" + (color == RED ? "RED" : "BLACK") + "]";
    }

}
