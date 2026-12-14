package androidx.datastore.preferences.protobuf;

/* loaded from: classes.dex */
public final class M {
    public static L a(Object obj, Object obj2) {
        L l10 = (L) obj;
        L l11 = (L) obj2;
        if (!l11.isEmpty()) {
            if (!l10.f21221a) {
                l10 = l10.b();
            }
            l10.a();
            if (!l11.isEmpty()) {
                l10.putAll(l11);
            }
        }
        return l10;
    }
}
