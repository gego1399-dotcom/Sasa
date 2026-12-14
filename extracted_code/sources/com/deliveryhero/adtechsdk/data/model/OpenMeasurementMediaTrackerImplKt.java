package com.deliveryhero.adtechsdk.data.model;

import Lf.c;
import com.deliveryhero.adtechsdk.domain.model.PresentationMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/model/PresentationMode;", "LLf/c;", "toOMPlayerState", "(Lcom/deliveryhero/adtechsdk/domain/model/PresentationMode;)LLf/c;", "adtechsdk-core_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class OpenMeasurementMediaTrackerImplKt {

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PresentationMode.values().length];
            try {
                iArr[PresentationMode.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PresentationMode.FULLSCREEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final c toOMPlayerState(PresentationMode presentationMode) {
        Intrinsics.d(presentationMode, "<this>");
        int i10 = WhenMappings.$EnumSwitchMapping$0[presentationMode.ordinal()];
        if (i10 == 1) {
            return c.NORMAL;
        }
        if (i10 == 2) {
            return c.FULLSCREEN;
        }
        throw new NoWhenBranchMatchedException();
    }
}
