package com.google.android.gms.common.stats;

import A.B;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

@Deprecated
/* loaded from: classes3.dex */
public abstract class StatsEvent extends AbstractSafeParcelable implements ReflectedParcelable {

    public interface Types {
        public static final int EVENT_TYPE_ACQUIRE_WAKE_LOCK = 7;
        public static final int EVENT_TYPE_RELEASE_WAKE_LOCK = 8;
    }

    public abstract int R();

    public abstract String c0();

    public abstract long f();

    public final String toString() {
        long f6 = f();
        int R5 = R();
        String c0 = c0();
        int length = String.valueOf(f6).length();
        StringBuilder sb2 = new StringBuilder(length + 1 + String.valueOf(R5).length() + 3 + c0.length());
        sb2.append(f6);
        sb2.append("\t");
        sb2.append(R5);
        return B.q(sb2, "\t-1", c0);
    }
}
