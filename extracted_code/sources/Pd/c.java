package Pd;

import android.os.Looper;
import androidx.room.H;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.i;
import kotlin.text.StringsKt;

/* loaded from: classes.dex */
public final /* synthetic */ class c extends i implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12444a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(int i10, Object obj, Class cls, String str, String str2, int i11, int i12) {
        super(i10, i11, cls, obj, str, str2);
        this.f12444a = i12;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f12444a) {
            case 0:
                ((d) this.receiver).getClass();
                String name = Thread.currentThread().getName();
                Intrinsics.c(name, "<get-threadName>(...)");
                return Boolean.valueOf(StringsKt.w1(name, "Firebase Background Thread #", false));
            case 1:
                ((d) this.receiver).getClass();
                String name2 = Thread.currentThread().getName();
                Intrinsics.c(name2, "<get-threadName>(...)");
                return Boolean.valueOf(StringsKt.w1(name2, "Firebase Blocking Thread #", false));
            case 2:
                ((d) this.receiver).getClass();
                return Boolean.valueOf(!Looper.getMainLooper().isCurrentThread());
            default:
                H.access$onClosed((H) this.receiver);
                return Unit.INSTANCE;
        }
    }
}
