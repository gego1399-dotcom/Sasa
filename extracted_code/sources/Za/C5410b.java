package za;

import P4.y;
import java.io.ObjectStreamException;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: za.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5410b implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final String f59079a;

    /* renamed from: b, reason: collision with root package name */
    public final String f59080b;

    public C5410b(String str, String str2) {
        this.f59079a = str2;
        this.f59080b = y.l0(str) ? null : str;
    }

    private final Object writeReplace() throws ObjectStreamException {
        return new C5409a(this.f59080b, this.f59079a);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C5410b) {
            C5410b c5410b = (C5410b) obj;
            String str = c5410b.f59080b;
            String str2 = this.f59080b;
            if ((str == null ? str2 == null : Intrinsics.areEqual(str, str2)) && Intrinsics.areEqual(c5410b.f59079a, this.f59079a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f59080b;
        return (str == null ? 0 : str.hashCode()) ^ this.f59079a.hashCode();
    }
}
