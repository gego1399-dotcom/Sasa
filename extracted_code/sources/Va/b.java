package Va;

import P4.y;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.login.CustomTabLoginMethodHandler;
import com.facebook.login.DeviceAuthMethodHandler;
import com.facebook.login.GetTokenLoginMethodHandler;
import com.facebook.login.InstagramAppLoginMethodHandler;
import com.facebook.login.KatanaProxyLoginMethodHandler;
import com.facebook.login.LoginClient;
import com.facebook.login.LoginMethodHandler;
import com.facebook.login.WebViewLoginMethodHandler;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class b implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16924a;

    public /* synthetic */ b(int i10) {
        this.f16924a = i10;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel source) {
        switch (this.f16924a) {
            case 0:
                Intrinsics.d(source, "source");
                return new CustomTabLoginMethodHandler(source);
            case 1:
                Intrinsics.d(source, "source");
                return new DeviceAuthMethodHandler(source);
            case 2:
                Intrinsics.d(source, "source");
                return new GetTokenLoginMethodHandler(source);
            case 3:
                Intrinsics.d(source, "source");
                return new InstagramAppLoginMethodHandler(source);
            case 4:
                Intrinsics.d(source, "source");
                return new KatanaProxyLoginMethodHandler(source);
            case 5:
                Intrinsics.d(source, "source");
                LoginClient loginClient = new LoginClient();
                loginClient.f26811b = -1;
                Parcelable[] readParcelableArray = source.readParcelableArray(LoginMethodHandler.class.getClassLoader());
                if (readParcelableArray == null) {
                    readParcelableArray = new Parcelable[0];
                }
                ArrayList arrayList = new ArrayList();
                int length = readParcelableArray.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        Object[] array = arrayList.toArray(new LoginMethodHandler[0]);
                        if (array == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                        }
                        loginClient.f26810a = (LoginMethodHandler[]) array;
                        loginClient.f26811b = source.readInt();
                        loginClient.f26816g = (LoginClient.Request) source.readParcelable(LoginClient.Request.class.getClassLoader());
                        HashMap B02 = y.B0(source);
                        loginClient.f26817h = B02 == null ? null : kotlin.collections.y.A(B02);
                        HashMap B03 = y.B0(source);
                        loginClient.f26818i = B03 != null ? kotlin.collections.y.A(B03) : null;
                        return loginClient;
                    }
                    Parcelable parcelable = readParcelableArray[i10];
                    LoginMethodHandler loginMethodHandler = parcelable instanceof LoginMethodHandler ? (LoginMethodHandler) parcelable : null;
                    if (loginMethodHandler != null) {
                        loginMethodHandler.f26847b = loginClient;
                    }
                    if (loginMethodHandler != null) {
                        arrayList.add(loginMethodHandler);
                    }
                    i10++;
                }
            default:
                Intrinsics.d(source, "source");
                return new WebViewLoginMethodHandler(source);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i10) {
        switch (this.f16924a) {
            case 0:
                return new CustomTabLoginMethodHandler[i10];
            case 1:
                return new DeviceAuthMethodHandler[i10];
            case 2:
                return new GetTokenLoginMethodHandler[i10];
            case 3:
                return new InstagramAppLoginMethodHandler[i10];
            case 4:
                return new KatanaProxyLoginMethodHandler[i10];
            case 5:
                return new LoginClient[i10];
            default:
                return new WebViewLoginMethodHandler[i10];
        }
    }
}
