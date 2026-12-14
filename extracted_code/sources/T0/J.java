package T0;

import a1.AbstractC1110j;
import a1.C1101a;
import a1.C1111k;
import a1.C1118r;
import android.view.View;
import android.view.translation.ViewTranslationCallback;
import androidx.compose.ui.platform.AndroidComposeView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import y.AbstractC5271n;

/* loaded from: classes3.dex */
public final class J implements ViewTranslationCallback {

    /* renamed from: a, reason: collision with root package name */
    public static final J f15257a = new J();

    public final boolean onClearTranslation(View view) {
        C1101a c1101a;
        Function0 function0;
        Intrinsics.b(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        v0.c contentCaptureManager = ((AndroidComposeView) view).getContentCaptureManager();
        contentCaptureManager.getClass();
        contentCaptureManager.f56560f = v0.a.f56549a;
        AbstractC5271n e10 = contentCaptureManager.e();
        Object[] objArr = e10.f57936c;
        long[] jArr = e10.f57934a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        C1111k c1111k = ((C1118r) objArr[(i10 << 3) + i12]).f19673a.f19669d;
                        if (a1.t.d(c1111k, a1.v.f19699C) != null && (c1101a = (C1101a) a1.t.d(c1111k, AbstractC1110j.m)) != null && (function0 = (Function0) c1101a.f19615b) != null) {
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return true;
                }
            }
            if (i10 == length) {
                return true;
            }
            i10++;
        }
    }

    public final boolean onHideTranslation(View view) {
        C1101a c1101a;
        Function1 function1;
        Intrinsics.b(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        v0.c contentCaptureManager = ((AndroidComposeView) view).getContentCaptureManager();
        contentCaptureManager.getClass();
        contentCaptureManager.f56560f = v0.a.f56549a;
        AbstractC5271n e10 = contentCaptureManager.e();
        Object[] objArr = e10.f57936c;
        long[] jArr = e10.f57934a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        C1111k c1111k = ((C1118r) objArr[(i10 << 3) + i12]).f19673a.f19669d;
                        if (Intrinsics.areEqual(a1.t.d(c1111k, a1.v.f19699C), Boolean.TRUE) && (c1101a = (C1101a) a1.t.d(c1111k, AbstractC1110j.f19643l)) != null && (function1 = (Function1) c1101a.f19615b) != null) {
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return true;
                }
            }
            if (i10 == length) {
                return true;
            }
            i10++;
        }
    }

    public final boolean onShowTranslation(View view) {
        C1101a c1101a;
        Function1 function1;
        Intrinsics.b(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        v0.c contentCaptureManager = ((AndroidComposeView) view).getContentCaptureManager();
        contentCaptureManager.getClass();
        contentCaptureManager.f56560f = v0.a.f56550b;
        AbstractC5271n e10 = contentCaptureManager.e();
        Object[] objArr = e10.f57936c;
        long[] jArr = e10.f57934a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        C1111k c1111k = ((C1118r) objArr[(i10 << 3) + i12]).f19673a.f19669d;
                        if (Intrinsics.areEqual(a1.t.d(c1111k, a1.v.f19699C), Boolean.FALSE) && (c1101a = (C1101a) a1.t.d(c1111k, AbstractC1110j.f19643l)) != null && (function1 = (Function1) c1101a.f19615b) != null) {
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return true;
                }
            }
            if (i10 == length) {
                return true;
            }
            i10++;
        }
    }
}
