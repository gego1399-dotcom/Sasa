package com.google.gson.internal.bind;

import A.B;
import com.google.gson.i;
import com.google.gson.m;
import com.google.gson.reflect.TypeToken;
import com.google.gson.x;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f33250a;

    /* renamed from: b, reason: collision with root package name */
    public final Field f33251b;

    /* renamed from: c, reason: collision with root package name */
    public final String f33252c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f33253d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f33254e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Method f33255f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f33256g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ x f33257h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ i f33258i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ TypeToken f33259j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f33260k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f33261l;

    public e(String str, Field field, boolean z5, boolean z6, Method method, boolean z10, x xVar, i iVar, TypeToken typeToken, boolean z11, boolean z12) {
        this.f33255f = method;
        this.f33256g = z10;
        this.f33257h = xVar;
        this.f33258i = iVar;
        this.f33259j = typeToken;
        this.f33260k = z11;
        this.f33261l = z12;
        this.f33250a = str;
        this.f33251b = field;
        this.f33252c = field.getName();
        this.f33253d = z5;
        this.f33254e = z6;
    }

    public final void a(Qe.b bVar, Object obj) {
        Object obj2;
        if (this.f33253d) {
            Method method = this.f33255f;
            if (method != null) {
                try {
                    obj2 = method.invoke(obj, null);
                } catch (InvocationTargetException e10) {
                    throw new m(B.m("Accessor ", Pe.c.d(method, false), " threw exception"), e10.getCause());
                }
            } else {
                obj2 = this.f33251b.get(obj);
            }
            if (obj2 == obj) {
                return;
            }
            bVar.c(this.f33250a);
            boolean z5 = this.f33256g;
            x xVar = this.f33257h;
            if (!z5) {
                xVar = new TypeAdapterRuntimeTypeWrapper(this.f33258i, xVar, this.f33259j.getType());
            }
            xVar.c(bVar, obj2);
        }
    }
}
