package io.sentry;

import java.util.Comparator;

/* loaded from: classes.dex */
public final class K0 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ((Breadcrumb) obj).getTimestamp().compareTo(((Breadcrumb) obj2).getTimestamp());
    }
}
