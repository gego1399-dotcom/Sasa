package com.deliveryhero.adtechsdk.data.model;

import Kf.g;
import com.deliveryhero.adtechsdk.domain.model.FriendlyObstructionType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/model/FriendlyObstructionType;", "LKf/g;", "toOMIDPurpose", "(Lcom/deliveryhero/adtechsdk/domain/model/FriendlyObstructionType;)LKf/g;", "adtechsdk-core_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class OpenMeasurementSessionImplKt {

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FriendlyObstructionType.values().length];
            try {
                iArr[FriendlyObstructionType.MEDIA_CONTROLS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FriendlyObstructionType.CLOSE_AD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FriendlyObstructionType.NOT_VISIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FriendlyObstructionType.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g toOMIDPurpose(FriendlyObstructionType friendlyObstructionType) {
        int i10 = WhenMappings.$EnumSwitchMapping$0[friendlyObstructionType.ordinal()];
        if (i10 == 1) {
            return g.f9202a;
        }
        if (i10 == 2) {
            return g.f9203b;
        }
        if (i10 == 3) {
            return g.f9204c;
        }
        if (i10 == 4) {
            return g.f9205d;
        }
        throw new NoWhenBranchMatchedException();
    }
}
