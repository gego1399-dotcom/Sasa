package D4;

import android.os.Build;

/* renamed from: D4.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public class C0254b extends AbstractC0255c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3303d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0254b(String str, String str2, int i10) {
        super(str, str2);
        this.f3303d = i10;
    }

    @Override // D4.AbstractC0255c
    public final boolean a() {
        switch (this.f3303d) {
            case 0:
                return true;
            case 1:
                return true;
            case 2:
                return false;
            case 3:
                return true;
            case 4:
                return Build.VERSION.SDK_INT >= 27;
            case 5:
                return Build.VERSION.SDK_INT >= 28;
            default:
                return Build.VERSION.SDK_INT >= 29;
        }
    }
}
