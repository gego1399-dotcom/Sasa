package androidx.datastore.preferences.protobuf;

/* loaded from: classes.dex */
public final class F {
    public static A a(long j10, Object obj) {
        A a2 = (A) n0.f21309c.h(j10, obj);
        if (((AbstractC1268b) a2).f21253a) {
            return a2;
        }
        int size = a2.size();
        Y r5 = ((Y) a2).r(size == 0 ? 10 : size * 2);
        n0.o(j10, obj, r5);
        return r5;
    }
}
