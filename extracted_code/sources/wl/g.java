package Wl;

import Vl.E;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
public final /* synthetic */ class g implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18128a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f18129b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ E f18130c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f18131d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f18132e;

    public /* synthetic */ g(E e10, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Ref.ObjectRef objectRef3) {
        this.f18130c = e10;
        this.f18129b = objectRef;
        this.f18131d = objectRef2;
        this.f18132e = objectRef3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f18128a;
        int intValue = ((Integer) obj).intValue();
        Long l10 = (Long) obj2;
        switch (i10) {
            case 0:
                long longValue = l10.longValue();
                if (intValue == 21589) {
                    if (longValue < 1) {
                        throw new IOException("bad zip: extended timestamp extra too short");
                    }
                    E e10 = this.f18130c;
                    byte readByte = e10.readByte();
                    boolean z5 = (readByte & 1) == 1;
                    boolean z6 = (readByte & 2) == 2;
                    boolean z10 = (readByte & 4) == 4;
                    long j10 = z5 ? 5L : 1L;
                    if (z6) {
                        j10 += 4;
                    }
                    if (z10) {
                        j10 += 4;
                    }
                    if (longValue < j10) {
                        throw new IOException("bad zip: extended timestamp extra too short");
                    }
                    if (z5) {
                        this.f18129b.f50892a = Integer.valueOf(e10.b());
                    }
                    if (z6) {
                        this.f18131d.f50892a = Integer.valueOf(e10.b());
                    }
                    if (z10) {
                        this.f18132e.f50892a = Integer.valueOf(e10.b());
                    }
                }
                return Unit.INSTANCE;
            default:
                long longValue2 = l10.longValue();
                if (intValue == 1) {
                    Ref.ObjectRef objectRef = this.f18129b;
                    if (objectRef.f50892a != null) {
                        throw new IOException("bad zip: NTFS extra attribute tag 0x0001 repeated");
                    }
                    if (longValue2 != 24) {
                        throw new IOException("bad zip: NTFS extra attribute tag 0x0001 size != 24");
                    }
                    E e11 = this.f18130c;
                    objectRef.f50892a = Long.valueOf(e11.c());
                    this.f18131d.f50892a = Long.valueOf(e11.c());
                    this.f18132e.f50892a = Long.valueOf(e11.c());
                }
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ g(Ref.ObjectRef objectRef, E e10, Ref.ObjectRef objectRef2, Ref.ObjectRef objectRef3) {
        this.f18129b = objectRef;
        this.f18130c = e10;
        this.f18131d = objectRef2;
        this.f18132e = objectRef3;
    }
}
