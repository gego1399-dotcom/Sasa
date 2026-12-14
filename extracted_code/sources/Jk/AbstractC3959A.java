package jk;

import kotlin.jvm.internal.Intrinsics;
import zk.C5431b;
import zk.C5432c;

/* renamed from: jk.A, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC3959A {

    /* renamed from: a, reason: collision with root package name */
    public static final C5432c f50155a;

    /* renamed from: b, reason: collision with root package name */
    public static final C5431b f50156b;

    static {
        C5432c c5432c = new C5432c("kotlin.jvm.JvmField");
        f50155a = c5432c;
        C5431b.j(c5432c);
        C5431b.j(new C5432c("kotlin.reflect.jvm.internal.ReflectionFactoryImpl"));
        f50156b = C5431b.e("kotlin/jvm/internal/RepeatableContainer", false);
    }

    public static final String a(String propertyName) {
        Intrinsics.d(propertyName, "propertyName");
        if (c(propertyName)) {
            return propertyName;
        }
        return "get" + Cm.l.n(propertyName);
    }

    public static final String b(String str) {
        String n;
        StringBuilder sb2 = new StringBuilder("set");
        if (c(str)) {
            n = str.substring(2);
            Intrinsics.c(n, "this as java.lang.String).substring(startIndex)");
        } else {
            n = Cm.l.n(str);
        }
        sb2.append(n);
        return sb2.toString();
    }

    public static final boolean c(String name) {
        Intrinsics.d(name, "name");
        if (kotlin.text.p.m1(name, "is", false) && name.length() != 2) {
            char charAt = name.charAt(2);
            if (Intrinsics.e(97, charAt) > 0 || Intrinsics.e(charAt, 122) > 0) {
                return true;
            }
        }
        return false;
    }
}
