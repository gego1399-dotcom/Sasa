package com.huawei.hms.maps;

import Wi.c;
import Xi.b;
import Zi.a;
import android.content.Context;
import bj.AbstractC1528b;
import bj.CallableC1527a;
import cj.C1661c;
import com.huawei.hms.feature.dynamic.DeferredLifecycleHelper;
import com.huawei.hms.feature.dynamic.IObjectWrapper;
import com.huawei.hms.feature.dynamic.LifecycleDelegate;
import com.huawei.hms.maps.internal.ICreator;
import com.huawei.hms.maps.internal.IDistanceCalculatorDelegate;
import com.huawei.hms.maps.internal.IMapAuthToProvider;
import com.huawei.hms.maps.internal.IMapClientIdentity;
import com.huawei.hms.maps.internal.IMapFragmentDelegate;
import com.huawei.hms.maps.internal.IMapViewDelegate;
import com.huawei.hms.maps.internal.IStreetViewPanoramaFragmentDelegate;
import com.huawei.hms.maps.internal.IStreetViewPanoramaViewDelegate;
import com.huawei.hms.maps.utils.DynamicUtil;
import com.huawei.hms.maps.utils.LogM;
import dj.C2999b;
import dj.C3000c;
import dj.f;
import dj.g;
import dj.m;
import dj.o;
import ej.d;
import ej.h;
import ij.e;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
abstract class maa<T extends LifecycleDelegate> extends DeferredLifecycleHelper<T> {

    /* renamed from: b, reason: collision with root package name */
    private b f34551b;

    /* renamed from: a, reason: collision with root package name */
    private boolean f34550a = false;

    /* renamed from: c, reason: collision with root package name */
    private ICreator f34552c = new ICreator.Stub() { // from class: com.huawei.hms.maps.maa.1
        @Override // com.huawei.hms.maps.internal.ICreator
        public void init(IObjectWrapper iObjectWrapper, int i10) {
        }

        @Override // com.huawei.hms.maps.internal.ICreator
        public void initAppContext(IObjectWrapper iObjectWrapper) {
        }

        @Override // com.huawei.hms.maps.internal.ICreator
        public IDistanceCalculatorDelegate newDistanceCalculatorDelegate(IObjectWrapper iObjectWrapper) {
            return null;
        }

        @Override // com.huawei.hms.maps.internal.ICreator
        public IMapAuthToProvider newMapAuthToProvider(IObjectWrapper iObjectWrapper) {
            return null;
        }

        @Override // com.huawei.hms.maps.internal.ICreator
        public IMapClientIdentity newMapClientIdentity(IObjectWrapper iObjectWrapper) {
            return null;
        }

        @Override // com.huawei.hms.maps.internal.ICreator
        public IMapFragmentDelegate newMapFragmentDelegate(IObjectWrapper iObjectWrapper, HuaweiMapOptions huaweiMapOptions) {
            return null;
        }

        @Override // com.huawei.hms.maps.internal.ICreator
        public IMapViewDelegate newMapViewDelegate(IObjectWrapper iObjectWrapper, HuaweiMapOptions huaweiMapOptions) {
            return null;
        }

        @Override // com.huawei.hms.maps.internal.ICreator
        public maf newPlaceDelegate(IObjectWrapper iObjectWrapper) {
            return null;
        }

        @Override // com.huawei.hms.maps.internal.ICreator
        public IStreetViewPanoramaFragmentDelegate newStreetViewPanoramaFragmentDelegate(IObjectWrapper iObjectWrapper) {
            return null;
        }

        @Override // com.huawei.hms.maps.internal.ICreator
        public IStreetViewPanoramaViewDelegate newStreetViewPanoramaViewDelegate(IObjectWrapper iObjectWrapper, StreetViewPanoramaOptions streetViewPanoramaOptions) {
            return null;
        }

        @Override // com.huawei.hms.maps.internal.ICreator
        public IMapFragmentDelegate newTextureMapFragmentDelegate(IObjectWrapper iObjectWrapper, HuaweiMapOptions huaweiMapOptions) {
            return null;
        }

        @Override // com.huawei.hms.maps.internal.ICreator
        public IMapViewDelegate newTextureMapViewDelegate(IObjectWrapper iObjectWrapper, HuaweiMapOptions huaweiMapOptions) {
            return null;
        }

        @Override // com.huawei.hms.maps.internal.ICreator
        public IStreetViewPanoramaFragmentDelegate optStreetViewPanoramaFragmentDelegate(IObjectWrapper iObjectWrapper, StreetViewPanoramaOptions streetViewPanoramaOptions) {
            return null;
        }
    };

    /* renamed from: com.huawei.hms.maps.maa$maa, reason: collision with other inner class name */
    public class C0007maa implements a {
        private C0007maa() {
        }

        @Override // Zi.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(ICreator iCreator) {
            maa.this.b();
            if (iCreator == null || iCreator == maa.this.f34552c) {
                maa.this.f34550a = false;
                LogM.e("AbsDeferredLifecycleHelper", "getCreator: creator == null, createdFlag = false");
            } else {
                LogM.i("AbsDeferredLifecycleHelper", "realCreateDelegate: start");
                maa.this.a(iCreator);
            }
        }
    }

    public class mab implements a {
        private mab() {
        }

        @Override // Zi.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) {
            maa.this.b();
            maa.this.f34550a = false;
            LogM.e("AbsDeferredLifecycleHelper", "getCreator: throwable = " + th2.getMessage() + "; createdFlag = " + maa.this.f34550a);
        }
    }

    public static class mac implements Zi.b {

        /* renamed from: a, reason: collision with root package name */
        private int f34558a;

        private mac() {
            this.f34558a = 0;
        }

        public static /* synthetic */ int a(mac macVar) {
            int i10 = macVar.f34558a + 1;
            macVar.f34558a = i10;
            return i10;
        }

        @Override // Zi.b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Wi.b apply(Wi.b bVar) {
            Zi.b bVar2 = new Zi.b() { // from class: com.huawei.hms.maps.maa.mac.1
                @Override // Zi.b
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public c apply(Throwable th2) {
                    if (mac.a(mac.this) > 3) {
                        Objects.requireNonNull(th2, "throwable is null");
                        return new C3000c(new CallableC1527a(th2));
                    }
                    LogM.w("AbsDeferredLifecycleHelper", "get MapCreator failed, retry counter :" + mac.this.f34558a);
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    d dVar = e.f47200a;
                    Objects.requireNonNull(timeUnit, "unit is null");
                    Objects.requireNonNull(dVar, "scheduler is null");
                    return new o(Math.max(500L, 0L), dVar);
                }
            };
            bVar.getClass();
            int i10 = Wi.a.f18029a;
            AbstractC1528b.a(Integer.MAX_VALUE, "maxConcurrency");
            AbstractC1528b.a(i10, "bufferSize");
            if (!(bVar instanceof C2999b)) {
                return new f(bVar, bVar2, i10, 0);
            }
            return C2999b.f42690a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        b bVar = this.f34551b;
        if (bVar == null || bVar.a()) {
            return;
        }
        this.f34551b.dispose();
        this.f34551b = null;
        LogM.d("AbsDeferredLifecycleHelper", "getCreator: disposable");
    }

    public abstract void a(ICreator iCreator);

    public void a(final Context context) {
        if (DynamicUtil.isAndroidN()) {
            return;
        }
        LogM.i("AbsDeferredLifecycleHelper", "getCreator: createdFlag = " + this.f34550a);
        if (this.f34550a) {
            return;
        }
        this.f34550a = true;
        b();
        g gVar = new g(new Callable<ICreator>() { // from class: com.huawei.hms.maps.maa.2
            @Override // java.util.concurrent.Callable
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ICreator call() {
                ICreator c2 = com.huawei.hms.maps.internal.mab.c(context);
                return c2 == null ? maa.this.f34552c : c2;
            }
        });
        h hVar = e.f47201b;
        Objects.requireNonNull(hVar, "scheduler is null");
        m mVar = new m(new m(gVar, hVar, 0), hVar, 1);
        Wi.g gVar2 = Vi.b.f17051a;
        if (gVar2 != null) {
            int i10 = Wi.a.f18029a;
            AbstractC1528b.a(i10, "bufferSize");
            f fVar = new f(mVar, gVar2, i10, 1);
            m mVar2 = new m(fVar, new mac(), 2);
            C1661c c1661c = new C1661c(new C0007maa(), new mab());
            mVar2.a(c1661c);
            this.f34551b = c1661c;
            LogM.i("AbsDeferredLifecycleHelper", "getCreator: execute");
            return;
        }
        throw new NullPointerException("scheduler == null");
    }
}
