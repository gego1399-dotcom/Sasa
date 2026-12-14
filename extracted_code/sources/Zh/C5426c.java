package zh;

import Sh.p;
import android.content.Intent;
import dev.fluttercommunity.plus.share.SharePlusPendingIntent;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: zh.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5426c implements p {

    /* renamed from: a, reason: collision with root package name */
    public io.flutter.plugin.common.a f59195a;

    /* renamed from: b, reason: collision with root package name */
    public AtomicBoolean f59196b;

    @Override // Sh.p
    public final boolean onActivityResult(int i10, int i11, Intent intent) {
        io.flutter.plugin.common.a aVar;
        if (i10 != 22643) {
            return false;
        }
        String str = SharePlusPendingIntent.f42469a;
        String f6 = q7.b.f();
        if (this.f59196b.compareAndSet(false, true) && (aVar = this.f59195a) != null) {
            Intrinsics.checkNotNull(aVar);
            aVar.success(f6);
            this.f59195a = null;
        }
        return true;
    }
}
