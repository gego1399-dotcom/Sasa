package g6;

import com.braze.ui.UserJavascriptInterfaceBase;
import kotlin.jvm.functions.Function0;

/* renamed from: g6.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3354a implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45208a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f45209b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f45210c;

    public /* synthetic */ C3354a(String str, String str2, int i10) {
        this.f45208a = i10;
        this.f45209b = str;
        this.f45210c = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String customAttribute$lambda$31;
        String customAttribute$lambda$32;
        switch (this.f45208a) {
            case 0:
                return com.braze.triggers.managers.b.b(this.f45209b, this.f45210c);
            case 1:
                return com.braze.triggers.managers.b.c(this.f45209b, this.f45210c);
            case 2:
                customAttribute$lambda$31 = UserJavascriptInterfaceBase.setCustomAttribute$lambda$31(this.f45209b, this.f45210c);
                return customAttribute$lambda$31;
            default:
                customAttribute$lambda$32 = UserJavascriptInterfaceBase.setCustomAttribute$lambda$32(this.f45209b, this.f45210c);
                return customAttribute$lambda$32;
        }
    }
}
