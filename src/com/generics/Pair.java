package com.generics;

import java.util.HashMap;
import java.util.Map;

// For Demo3
public class Pair<K, V> {
    Map <K, V> map = new HashMap<>();


    public void AddKeyValue(K k,V v)
    {
        map.put(k,v);
    }

    public V getValue(K k){
        return map.get(k);
    }
}
