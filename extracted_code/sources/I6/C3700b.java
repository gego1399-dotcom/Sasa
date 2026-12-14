package i6;

import com.braze.BrazeUser;
import com.braze.ui.UserJavascriptInterfaceBase;
import com.braze.ui.actions.brazeactions.steps.AddToCustomAttributeArrayStep;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: i6.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3700b implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46965a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f46966b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f46967c;

    public /* synthetic */ C3700b(String str, String str2, int i10) {
        this.f46965a = i10;
        this.f46966b = str;
        this.f46967c = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit removeFromCustomAttributeArray$lambda$22;
        Unit addToCustomAttributeArray$lambda$21;
        Unit addAlias$lambda$28;
        Unit run$lambda$1;
        switch (this.f46965a) {
            case 0:
                removeFromCustomAttributeArray$lambda$22 = UserJavascriptInterfaceBase.removeFromCustomAttributeArray$lambda$22(this.f46966b, this.f46967c, (BrazeUser) obj);
                return removeFromCustomAttributeArray$lambda$22;
            case 1:
                addToCustomAttributeArray$lambda$21 = UserJavascriptInterfaceBase.addToCustomAttributeArray$lambda$21(this.f46966b, this.f46967c, (BrazeUser) obj);
                return addToCustomAttributeArray$lambda$21;
            case 2:
                addAlias$lambda$28 = UserJavascriptInterfaceBase.addAlias$lambda$28(this.f46966b, this.f46967c, (BrazeUser) obj);
                return addAlias$lambda$28;
            default:
                run$lambda$1 = AddToCustomAttributeArrayStep.run$lambda$1(this.f46966b, this.f46967c, (BrazeUser) obj);
                return run$lambda$1;
        }
    }
}
