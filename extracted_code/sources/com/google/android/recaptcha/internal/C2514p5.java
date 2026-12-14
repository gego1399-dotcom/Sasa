package com.google.android.recaptcha.internal;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.android.recaptcha.internal.p5, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2514p5 extends AbstractC2505o5 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f32590d;

    /* renamed from: e, reason: collision with root package name */
    public final transient Object f32591e;

    public /* synthetic */ C2514p5(int i10, Object obj) {
        this.f32590d = i10;
        this.f32591e = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f32590d) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    C2523q5 c2523q5 = (C2523q5) this.f32591e;
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    Collection collection = (Collection) c2523q5.a().get(key);
                    if (collection != null && collection.contains(value)) {
                        return true;
                    }
                }
                return false;
            default:
                return this.f32591e.equals(obj);
        }
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2433g5
    public final AbstractC2597z f() {
        switch (this.f32590d) {
            case 0:
                return new C2487m5((C2523q5) this.f32591e);
            default:
                return new C2540s5(this.f32591e);
        }
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2505o5, java.util.Collection, java.util.Set
    public int hashCode() {
        switch (this.f32590d) {
            case 1:
                return this.f32591e.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        switch (this.f32590d) {
            case 0:
                return new C2487m5((C2523q5) this.f32591e);
            default:
                return new C2540s5(this.f32591e);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f32590d) {
            case 0:
                return ((C2523q5) this.f32591e).f32603b;
            default:
                return 1;
        }
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2433g5
    public final boolean t() {
        switch (this.f32590d) {
        }
        return false;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        switch (this.f32590d) {
            case 1:
                String obj = this.f32591e.toString();
                return Rh.C.u(new StringBuilder(String.valueOf(obj).length() + 2), "[", obj, "]");
            default:
                return super.toString();
        }
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2433g5
    public int w(Object[] objArr) {
        switch (this.f32590d) {
            case 1:
                objArr[0] = this.f32591e;
                return 1;
            default:
                return super.w(objArr);
        }
    }
}
