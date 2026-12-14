package oi;

import Mi.n;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.C1253t;
import h0.AbstractC3508t;
import h0.I0;
import java.util.LinkedHashMap;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ui.InterfaceC4975s;

/* renamed from: oi.e, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4529e {

    /* renamed from: a, reason: collision with root package name */
    public boolean f53556a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f53557b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f53558c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f53559d;

    /* renamed from: e, reason: collision with root package name */
    public Object f53560e;

    /* renamed from: f, reason: collision with root package name */
    public Object f53561f;

    public /* synthetic */ C4529e(TextView textView) {
        this.f53560e = null;
        this.f53561f = null;
        this.f53556a = false;
        this.f53557b = false;
        this.f53559d = textView;
    }

    public void a() {
        CompoundButton compoundButton = (CompoundButton) this.f53559d;
        Drawable buttonDrawable = compoundButton.getButtonDrawable();
        if (buttonDrawable != null) {
            if (this.f53556a || this.f53557b) {
                Drawable mutate = buttonDrawable.mutate();
                if (this.f53556a) {
                    mutate.setTintList((ColorStateList) this.f53560e);
                }
                if (this.f53557b) {
                    mutate.setTintMode((PorterDuff.Mode) this.f53561f);
                }
                if (mutate.isStateful()) {
                    mutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(mutate);
            }
        }
    }

    public void b() {
        C1253t c1253t = (C1253t) this.f53559d;
        Drawable checkMarkDrawable = c1253t.getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.f53556a || this.f53557b) {
                Drawable mutate = checkMarkDrawable.mutate();
                if (this.f53556a) {
                    mutate.setTintList((ColorStateList) this.f53560e);
                }
                if (this.f53557b) {
                    mutate.setTintMode((PorterDuff.Mode) this.f53561f);
                }
                if (mutate.isStateful()) {
                    mutate.setState(c1253t.getDrawableState());
                }
                c1253t.setCheckMarkDrawable(mutate);
            }
        }
    }

    public Object c() {
        if (this.f53556a) {
            return null;
        }
        Object obj = this.f53561f;
        if (obj != null) {
            return obj;
        }
        AbstractC3508t.d("Unexpected form of a provided value");
        throw new KotlinNothingValueException();
    }

    public void d(InterfaceC4975s plugin, Function1 function1) {
        Intrinsics.d(plugin, "plugin");
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f53560e;
        linkedHashMap.put(plugin.getKey(), new C4527c((Function1) linkedHashMap.get(plugin.getKey()), function1, 0));
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) this.f53559d;
        if (linkedHashMap2.containsKey(plugin.getKey())) {
            return;
        }
        linkedHashMap2.put(plugin.getKey(), new C4528d(0, plugin));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005c A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:3:0x0022, B:5:0x0029, B:8:0x002f, B:9:0x0055, B:11:0x005c, B:12:0x0063, B:14:0x006a, B:21:0x003e, B:23:0x0044, B:25:0x004a), top: B:2:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006a A[Catch: all -> 0x003b, TRY_LEAVE, TryCatch #1 {all -> 0x003b, blocks: (B:3:0x0022, B:5:0x0029, B:8:0x002f, B:9:0x0055, B:11:0x005c, B:12:0x0063, B:14:0x006a, B:21:0x003e, B:23:0x0044, B:25:0x004a), top: B:2:0x0022 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void e(android.util.AttributeSet r9, int r10) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.f53559d
            r1 = r0
            android.widget.CompoundButton r1 = (android.widget.CompoundButton) r1
            android.content.Context r0 = r1.getContext()
            int[] r3 = k.AbstractC3997a.m
            com.google.android.gms.auth.api.signin.internal.i r7 = com.google.android.gms.auth.api.signin.internal.i.J(r0, r9, r3, r10)
            java.lang.Object r0 = r7.f28678c
            android.content.res.TypedArray r0 = (android.content.res.TypedArray) r0
            android.content.Context r2 = r1.getContext()
            java.lang.Object r4 = r7.f28678c
            r5 = r4
            android.content.res.TypedArray r5 = (android.content.res.TypedArray) r5
            r4 = r9
            r6 = r10
            R1.W.k(r1, r2, r3, r4, r5, r6)
            r9 = 1
            boolean r10 = r0.hasValue(r9)     // Catch: java.lang.Throwable -> L3b
            r2 = 0
            if (r10 == 0) goto L3e
            int r9 = r0.getResourceId(r9, r2)     // Catch: java.lang.Throwable -> L3b
            if (r9 == 0) goto L3e
            android.content.Context r10 = r1.getContext()     // Catch: java.lang.Throwable -> L3b android.content.res.Resources.NotFoundException -> L3e
            android.graphics.drawable.Drawable r9 = Hf.c.D(r10, r9)     // Catch: java.lang.Throwable -> L3b android.content.res.Resources.NotFoundException -> L3e
            r1.setButtonDrawable(r9)     // Catch: java.lang.Throwable -> L3b android.content.res.Resources.NotFoundException -> L3e
            goto L55
        L3b:
            r0 = move-exception
            r9 = r0
            goto L7b
        L3e:
            boolean r9 = r0.hasValue(r2)     // Catch: java.lang.Throwable -> L3b
            if (r9 == 0) goto L55
            int r9 = r0.getResourceId(r2, r2)     // Catch: java.lang.Throwable -> L3b
            if (r9 == 0) goto L55
            android.content.Context r10 = r1.getContext()     // Catch: java.lang.Throwable -> L3b
            android.graphics.drawable.Drawable r9 = Hf.c.D(r10, r9)     // Catch: java.lang.Throwable -> L3b
            r1.setButtonDrawable(r9)     // Catch: java.lang.Throwable -> L3b
        L55:
            r9 = 2
            boolean r10 = r0.hasValue(r9)     // Catch: java.lang.Throwable -> L3b
            if (r10 == 0) goto L63
            android.content.res.ColorStateList r9 = r7.x(r9)     // Catch: java.lang.Throwable -> L3b
            r1.setButtonTintList(r9)     // Catch: java.lang.Throwable -> L3b
        L63:
            r9 = 3
            boolean r10 = r0.hasValue(r9)     // Catch: java.lang.Throwable -> L3b
            if (r10 == 0) goto L77
            r10 = -1
            int r9 = r0.getInt(r9, r10)     // Catch: java.lang.Throwable -> L3b
            r10 = 0
            android.graphics.PorterDuff$Mode r9 = androidx.appcompat.widget.AbstractC1249q0.c(r9, r10)     // Catch: java.lang.Throwable -> L3b
            r1.setButtonTintMode(r9)     // Catch: java.lang.Throwable -> L3b
        L77:
            r7.K()
            return
        L7b:
            r7.K()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: oi.C4529e.e(android.util.AttributeSet, int):void");
    }

    public C4529e() {
        this.f53559d = new LinkedHashMap();
        this.f53560e = new LinkedHashMap();
        this.f53561f = new LinkedHashMap();
        this.f53556a = true;
        this.f53557b = true;
        int i10 = n.f10347a;
    }

    public C4529e(androidx.compose.runtime.e eVar, Object obj, boolean z5, I0 i02, boolean z6) {
        this.f53559d = eVar;
        this.f53556a = z5;
        this.f53560e = i02;
        this.f53557b = z6;
        this.f53561f = obj;
        this.f53558c = true;
    }
}
