package gk;

import java.lang.reflect.Field;
import java.lang.reflect.Member;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class x extends z {

    /* renamed from: a, reason: collision with root package name */
    public final Field f45519a;

    public x(Field member) {
        Intrinsics.d(member, "member");
        this.f45519a = member;
    }

    @Override // gk.z
    public final Member b() {
        return this.f45519a;
    }

    public final Field f() {
        return this.f45519a;
    }
}
