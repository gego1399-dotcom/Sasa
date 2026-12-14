package Ig;

import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import java.lang.reflect.Method;

/* renamed from: Ig.h, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0522h extends S {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f8042k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Class f8043l;
    public final /* synthetic */ Executable m;

    public /* synthetic */ C0522h(Executable executable, Class cls, int i10) {
        this.f8042k = i10;
        this.m = executable;
        this.f8043l = cls;
    }

    @Override // Ig.S
    public final Object e() {
        switch (this.f8042k) {
            case 0:
                return ((Constructor) this.m).newInstance(null);
            default:
                return ((Method) this.m).invoke(null, this.f8043l, Object.class);
        }
    }

    public final String toString() {
        switch (this.f8042k) {
        }
        return this.f8043l.getName();
    }
}
