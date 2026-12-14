package com.incognia.internal;

import java.util.Comparator;
import java.util.Map;

/* loaded from: classes4.dex */
public final class sw implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return P4.y.D((Long) ((Map.Entry) obj2).getValue(), (Long) ((Map.Entry) obj).getValue());
    }
}
