package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.z3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2367z3 extends G3 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f30516e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BinderC2118a3 f30517f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ M3 f30518g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2367z3(M3 m32, BinderC2118a3 binderC2118a3, int i10) {
        super(m32, true);
        this.f30516e = i10;
        switch (i10) {
            case 1:
                this.f30517f = binderC2118a3;
                Objects.requireNonNull(m32);
                this.f30518g = m32;
                super(m32, true);
                break;
            case 2:
                this.f30517f = binderC2118a3;
                Objects.requireNonNull(m32);
                this.f30518g = m32;
                super(m32, true);
                break;
            case 3:
                this.f30517f = binderC2118a3;
                Objects.requireNonNull(m32);
                this.f30518g = m32;
                super(m32, true);
                break;
            case 4:
                this.f30517f = binderC2118a3;
                Objects.requireNonNull(m32);
                this.f30518g = m32;
                super(m32, true);
                break;
            case 5:
                this.f30517f = binderC2118a3;
                Objects.requireNonNull(m32);
                this.f30518g = m32;
                super(m32, true);
                break;
            case 6:
                this.f30517f = binderC2118a3;
                Objects.requireNonNull(m32);
                this.f30518g = m32;
                super(m32, true);
                break;
            default:
                this.f30517f = binderC2118a3;
                Objects.requireNonNull(m32);
                this.f30518g = m32;
                break;
        }
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void a() {
        switch (this.f30516e) {
            case 0:
                ((InterfaceC2148d3) Preconditions.checkNotNull(this.f30518g.f29830h)).getGmpAppId(this.f30517f);
                break;
            case 1:
                ((InterfaceC2148d3) Preconditions.checkNotNull(this.f30518g.f29830h)).getCachedAppInstanceId(this.f30517f);
                break;
            case 2:
                ((InterfaceC2148d3) Preconditions.checkNotNull(this.f30518g.f29830h)).generateEventId(this.f30517f);
                break;
            case 3:
                ((InterfaceC2148d3) Preconditions.checkNotNull(this.f30518g.f29830h)).getCurrentScreenName(this.f30517f);
                break;
            case 4:
                ((InterfaceC2148d3) Preconditions.checkNotNull(this.f30518g.f29830h)).getCurrentScreenClass(this.f30517f);
                break;
            case 5:
                ((InterfaceC2148d3) Preconditions.checkNotNull(this.f30518g.f29830h)).getAppInstanceId(this.f30517f);
                break;
            default:
                ((InterfaceC2148d3) Preconditions.checkNotNull(this.f30518g.f29830h)).getSessionId(this.f30517f);
                break;
        }
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void b() {
        switch (this.f30516e) {
            case 0:
                this.f30517f.p0(null);
                break;
            case 1:
                this.f30517f.p0(null);
                break;
            case 2:
                this.f30517f.p0(null);
                break;
            case 3:
                this.f30517f.p0(null);
                break;
            case 4:
                this.f30517f.p0(null);
                break;
            case 5:
                this.f30517f.p0(null);
                break;
            default:
                this.f30517f.p0(null);
                break;
        }
    }
}
