package com.google.android.gms.internal.identity;

import Yb.h;
import android.os.Parcel;
import com.google.android.gms.common.api.internal.TaskUtil;
import tc.C4874j;

/* loaded from: classes3.dex */
public final class r extends h implements S {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f29523b;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C4874j f29524q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f29525r;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(C4874j c4874j, h hVar, int i10) {
        this();
        this.f29523b = i10;
        this.f29524q = c4874j;
        this.f29525r = hVar;
    }

    private final void I0() {
    }

    @Override // Yb.h
    public final boolean G0(int i10, Parcel parcel) {
        if (i10 != 1) {
            if (i10 != 2) {
                return false;
            }
            a();
            return true;
        }
        zzl zzlVar = (zzl) AbstractC2105k.a(parcel, zzl.CREATOR);
        AbstractC2105k.d(parcel);
        t(zzlVar);
        return true;
    }

    @Override // com.google.android.gms.internal.identity.S
    public final void a() {
        switch (this.f29523b) {
            case 0:
                ((B) this.f29525r).J0();
                break;
            case 1:
                break;
            default:
                ((E) this.f29525r).a();
                break;
        }
    }

    @Override // com.google.android.gms.internal.identity.S
    public final void t(zzl zzlVar) {
        switch (this.f29523b) {
            case 0:
                TaskUtil.setResultOrApiException(zzlVar.f29575a, this.f29524q);
                break;
            case 1:
                TaskUtil.setResultOrApiException(zzlVar.f29575a, this.f29525r, this.f29524q);
                break;
            default:
                TaskUtil.setResultOrApiException(zzlVar.f29575a, this.f29524q);
                break;
        }
    }

    public r() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback", 3);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public r(Boolean bool, C4874j c4874j) {
        this();
        this.f29523b = 1;
        this.f29525r = bool;
        this.f29524q = c4874j;
    }
}
