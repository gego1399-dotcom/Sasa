package gk;

import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import qk.InterfaceC4672e;

/* loaded from: classes4.dex */
public final class u extends z implements InterfaceC4672e {

    /* renamed from: a, reason: collision with root package name */
    public final Constructor f45517a;

    public u(Constructor member) {
        Intrinsics.d(member, "member");
        this.f45517a = member;
    }

    @Override // gk.z
    public final Member b() {
        return this.f45517a;
    }

    public final Constructor f() {
        return this.f45517a;
    }

    @Override // qk.InterfaceC4672e
    public final ArrayList getTypeParameters() {
        TypeVariable[] typeParameters = this.f45517a.getTypeParameters();
        Intrinsics.c(typeParameters, "member.typeParameters");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable typeVariable : typeParameters) {
            arrayList.add(new F(typeVariable));
        }
        return arrayList;
    }
}
