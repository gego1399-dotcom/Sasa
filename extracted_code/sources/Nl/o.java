package Nl;

import java.io.IOException;
import java.util.List;
import kotlin.Unit;

/* loaded from: classes4.dex */
public final class o extends Jl.a {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10922e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r f10923f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f10924g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(String str, r rVar, int i10, Object obj, int i11) {
        super(str, true);
        this.f10922e = i11;
        this.f10923f = rVar;
        this.f10924g = i10;
    }

    @Override // Jl.a
    public final long a() {
        switch (this.f10922e) {
            case 0:
                this.f10923f.f10942k.getClass();
                try {
                    this.f10923f.f10951w.g(this.f10924g, EnumC0630b.CANCEL);
                    synchronized (this.f10923f) {
                        this.f10923f.f10953y.remove(Integer.valueOf(this.f10924g));
                    }
                } catch (IOException unused) {
                }
                return -1L;
            case 1:
                this.f10923f.f10942k.getClass();
                try {
                    this.f10923f.f10951w.g(this.f10924g, EnumC0630b.CANCEL);
                    synchronized (this.f10923f) {
                        this.f10923f.f10953y.remove(Integer.valueOf(this.f10924g));
                    }
                } catch (IOException unused2) {
                }
                return -1L;
            default:
                this.f10923f.f10942k.getClass();
                synchronized (this.f10923f) {
                    this.f10923f.f10953y.remove(Integer.valueOf(this.f10924g));
                    Unit unit = Unit.INSTANCE;
                }
                return -1L;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(String str, r rVar, int i10, List list, boolean z5) {
        super(str, true);
        this.f10922e = 0;
        this.f10923f = rVar;
        this.f10924g = i10;
    }
}
