package com.braze.requests.framework.queue;

import P4.y;
import java.util.Comparator;

/* loaded from: classes.dex */
public final class b implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return y.D(Long.valueOf(((com.braze.requests.framework.h) obj).f25044b), Long.valueOf(((com.braze.requests.framework.h) obj2).f25044b));
    }
}
