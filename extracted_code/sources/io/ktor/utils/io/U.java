package io.ktor.utils.io;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* loaded from: classes4.dex */
public final class U {

    /* renamed from: b, reason: collision with root package name */
    public static final List f47662b = CollectionsKt.listOf(new U(1), new U(2), new U(4));

    /* renamed from: a, reason: collision with root package name */
    public final int f47663a;

    public /* synthetic */ U(int i10) {
        this.f47663a = i10;
    }

    public static String a(int i10) {
        if (i10 == 1) {
            return "CR";
        }
        if (i10 == 2) {
            return "LF";
        }
        if (i10 == 4) {
            return "CRLF";
        }
        List list = f47662b;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if ((((U) obj).f47663a | i10) == i10) {
                arrayList.add(obj);
            }
        }
        return arrayList.toString();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof U) {
            return this.f47663a == ((U) obj).f47663a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f47663a);
    }

    public final String toString() {
        return a(this.f47663a);
    }
}
