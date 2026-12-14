package com.huawei.hms.maps.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import com.huawei.hms.maps.model.MapAuthInfo;

/* loaded from: classes4.dex */
public interface IMapAuthToProvider extends IInterface {

    public static abstract class Stub extends Binder implements IMapAuthToProvider {

        public static class Proxy implements IMapAuthToProvider {

            /* renamed from: a, reason: collision with root package name */
            private IBinder f34532a;

            public Proxy(IBinder iBinder) {
                this.f34532a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f34532a;
            }

            public String getInterfaceDescriptor() {
                return "com.huawei.hms.maps.internal.IMapAuthToProvider";
            }

            @Override // com.huawei.hms.maps.internal.IMapAuthToProvider
            public void notifyProvierAuthInfo(MapAuthInfo mapAuthInfo) {
                com.huawei.hms.maps.model.internal.mab.a(this.f34532a, "com.huawei.hms.maps.internal.IMapAuthToProvider", 1, mapAuthInfo);
            }
        }

        public static IMapAuthToProvider asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.huawei.hms.maps.internal.IMapAuthToProvider");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IMapAuthToProvider)) ? new Proxy(iBinder) : (IMapAuthToProvider) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    void notifyProvierAuthInfo(MapAuthInfo mapAuthInfo);
}
