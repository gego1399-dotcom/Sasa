package ya;

import java.util.Arrays;

/* renamed from: ya.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC5330d {
    /* JADX INFO: Fake field, exist only in values array */
    NONE(false),
    FACEBOOK_APPLICATION_WEB(true),
    /* JADX INFO: Fake field, exist only in values array */
    FACEBOOK_APPLICATION_NATIVE(true),
    FACEBOOK_APPLICATION_SERVICE(true),
    WEB_VIEW(true),
    CHROME_CUSTOM_TAB(true),
    /* JADX INFO: Fake field, exist only in values array */
    TEST_USER(true),
    /* JADX INFO: Fake field, exist only in values array */
    CLIENT_TOKEN(true),
    DEVICE_AUTH(true),
    INSTAGRAM_APPLICATION_WEB(true),
    INSTAGRAM_CUSTOM_CHROME_TAB(true),
    INSTAGRAM_WEB_VIEW(true);


    /* renamed from: a, reason: collision with root package name */
    public final boolean f58414a;

    EnumC5330d(boolean z5) {
        this.f58414a = z5;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static EnumC5330d[] valuesCustom() {
        return (EnumC5330d[]) Arrays.copyOf(values(), 12);
    }
}
