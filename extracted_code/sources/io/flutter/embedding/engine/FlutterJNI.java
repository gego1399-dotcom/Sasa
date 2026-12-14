package io.flutter.embedding.engine;

import A0.AbstractC0071o;
import Em.X;
import Hf.c;
import Hh.u;
import Hh.w;
import Ih.b;
import Ih.h;
import Ih.i;
import Ih.j;
import Kh.a;
import Rh.C;
import Rh.D;
import Sh.e;
import Sh.t;
import Ye.p;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.LocaleList;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.view.Choreographer;
import android.view.Surface;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import androidx.fragment.app.N;
import io.flutter.embedding.engine.mutatorsstack.FlutterMutatorsStack;
import io.flutter.embedding.engine.renderer.SurfaceTextureWrapper;
import io.flutter.embedding.engine.renderer.k;
import io.flutter.plugin.platform.n;
import io.flutter.plugin.platform.q;
import io.flutter.plugin.platform.r;
import io.flutter.view.FlutterCallbackInformation;
import io.flutter.view.TextureRegistry$ImageConsumer;
import io.flutter.view.d;
import io.flutter.view.f;
import io.flutter.view.s;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes.dex */
public class FlutterJNI {
    private static final String TAG = "FlutterJNI";
    private static j asyncWaitForVsyncDelegate = null;
    private static float displayDensity = -1.0f;
    private static float displayHeight = -1.0f;
    private static float displayWidth = -1.0f;
    private static boolean initCalled = false;
    private static boolean loadLibraryCalled = false;
    private static boolean prefetchDefaultFontManagerCalled = false;
    private static float refreshRateFPS = 60.0f;
    private static String vmServiceUri;
    private i accessibilityDelegate;
    private a deferredComponentManager;
    private Th.a localizationPlugin;
    private Long nativeShellHolderId;
    private Jh.j platformMessageHandler;
    private r platformViewsController;
    private q platformViewsController2;
    private D settingsChannel;
    private ReentrantReadWriteLock shellHolderLock = new ReentrantReadWriteLock();
    private final Set<b> engineLifecycleListeners = new CopyOnWriteArraySet();
    private final Set<io.flutter.embedding.engine.renderer.j> flutterUiDisplayListeners = new CopyOnWriteArraySet();
    private final Set<k> flutterUiResizeListeners = new CopyOnWriteArraySet();
    private final Looper mainLooper = Looper.getMainLooper();

    private static void asyncWaitForVsync(long j10) {
        j jVar = asyncWaitForVsyncDelegate;
        if (jVar == null) {
            throw new IllegalStateException("An AsyncWaitForVsyncDelegate must be registered with FlutterJNI before asyncWaitForVsync() is invoked.");
        }
        Zg.a aVar = (Zg.a) jVar;
        aVar.getClass();
        Choreographer choreographer = Choreographer.getInstance();
        s sVar = (s) aVar.f19319b;
        io.flutter.view.r rVar = sVar.f47624c;
        if (rVar != null) {
            rVar.f47618a = j10;
            sVar.f47624c = null;
        } else {
            rVar = new io.flutter.view.r(sVar, j10);
        }
        choreographer.postFrameCallback(rVar);
    }

    public static Bitmap decodeImage(ByteBuffer byteBuffer, long j10) {
        if (Build.VERSION.SDK_INT >= 28) {
            return c.y(byteBuffer, new h(j10));
        }
        return null;
    }

    private void ensureAttachedToNative() {
        if (this.nativeShellHolderId == null) {
            throw new RuntimeException("Cannot execute operation because FlutterJNI is not attached to native.");
        }
    }

    private void ensureNotAttachedToNative() {
        if (this.nativeShellHolderId != null) {
            throw new RuntimeException("Cannot execute operation because FlutterJNI is attached to native.");
        }
    }

    private void ensureRunningOnMainThread() {
        if (Looper.myLooper() == this.mainLooper) {
            return;
        }
        throw new RuntimeException("Methods marked with @UiThread must be executed on the main thread. Current thread: " + Thread.currentThread().getName());
    }

    public static String getVMServiceUri() {
        return vmServiceUri;
    }

    private void handlePlatformMessageResponse(int i10, ByteBuffer byteBuffer) {
        e eVar;
        Jh.j jVar = this.platformMessageHandler;
        if (jVar == null || (eVar = (e) ((Jh.i) jVar).f8525f.remove(Integer.valueOf(i10))) == null) {
            return;
        }
        try {
            eVar.a(byteBuffer);
            if (byteBuffer == null || !byteBuffer.isDirect()) {
                return;
            }
            byteBuffer.limit(0);
        } catch (Error e10) {
            Thread currentThread = Thread.currentThread();
            if (currentThread.getUncaughtExceptionHandler() == null) {
                throw e10;
            }
            currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, e10);
        } catch (Exception e11) {
            Log.e("DartMessenger", "Uncaught exception in binary message reply handler", e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$loadLibrary$0(String str) {
    }

    private native long nativeAttach(FlutterJNI flutterJNI);

    private native void nativeCleanupMessageData(long j10);

    private native void nativeDeferredComponentInstallFailure(int i10, String str, boolean z5);

    private native void nativeDestroy(long j10);

    private native void nativeDispatchEmptyPlatformMessage(long j10, String str, int i10);

    private native void nativeDispatchPlatformMessage(long j10, String str, ByteBuffer byteBuffer, int i10, int i11);

    private native void nativeDispatchPointerDataPacket(long j10, ByteBuffer byteBuffer, int i10);

    private native void nativeDispatchSemanticsAction(long j10, int i10, int i11, ByteBuffer byteBuffer, int i12);

    private native boolean nativeFlutterTextUtilsIsEmoji(int i10);

    private native boolean nativeFlutterTextUtilsIsEmojiModifier(int i10);

    private native boolean nativeFlutterTextUtilsIsEmojiModifierBase(int i10);

    private native boolean nativeFlutterTextUtilsIsRegionalIndicator(int i10);

    private native boolean nativeFlutterTextUtilsIsVariationSelector(int i10);

    private native Bitmap nativeGetBitmap(long j10);

    private native boolean nativeGetIsSoftwareRenderingEnabled();

    public static native void nativeImageHeaderCallback(long j10, int i10, int i11);

    private static native void nativeInit(Context context, String[] strArr, String str, String str2, String str3, long j10, int i10);

    private native void nativeInvokePlatformMessageEmptyResponseCallback(long j10, int i10);

    private native void nativeInvokePlatformMessageResponseCallback(long j10, int i10, ByteBuffer byteBuffer, int i11);

    private native boolean nativeIsSurfaceControlEnabled(long j10);

    private native void nativeLoadDartDeferredLibrary(long j10, int i10, String[] strArr);

    @Deprecated
    public static native FlutterCallbackInformation nativeLookupCallbackInformation(long j10);

    private native void nativeMarkTextureFrameAvailable(long j10, long j11);

    private native void nativeNotifyLowMemoryWarning(long j10);

    private native void nativeOnVsync(long j10, long j11, long j12);

    private static native void nativePrefetchDefaultFontManager();

    private native void nativeRegisterImageTexture(long j10, long j11, WeakReference<TextureRegistry$ImageConsumer> weakReference, boolean z5);

    private native void nativeRegisterTexture(long j10, long j11, WeakReference<SurfaceTextureWrapper> weakReference);

    private native void nativeRunBundleAndSnapshotFromLibrary(long j10, String str, String str2, String str3, AssetManager assetManager, List<String> list, long j11);

    private native void nativeScheduleFrame(long j10);

    private native void nativeSetAccessibilityFeatures(long j10, int i10);

    private native void nativeSetSemanticsEnabled(long j10, boolean z5);

    private native void nativeSetViewportMetrics(long j10, float f6, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, int[] iArr, int[] iArr2, int[] iArr3, int i25, int i26, int i27, int i28);

    private native FlutterJNI nativeSpawn(long j10, String str, String str2, String str3, List<String> list, long j11);

    private native void nativeSurfaceChanged(long j10, int i10, int i11);

    private native void nativeSurfaceCreated(long j10, Surface surface);

    private native void nativeSurfaceDestroyed(long j10);

    private native void nativeSurfaceWindowChanged(long j10, Surface surface);

    private native void nativeUnregisterTexture(long j10, long j11);

    private native void nativeUpdateDisplayMetrics(long j10);

    private native void nativeUpdateJavaAssetManager(long j10, AssetManager assetManager, String str);

    private native void nativeUpdateRefreshRate(float f6);

    private void onPreEngineRestart() {
        Iterator<b> it = this.engineLifecycleListeners.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    private void setApplicationLocale(String str) {
        ensureRunningOnMainThread();
        i iVar = this.accessibilityDelegate;
        if (iVar != null) {
            ((f) ((Zg.a) iVar).f19319b).m = str;
        }
    }

    private void updateCustomAccessibilityActions(ByteBuffer byteBuffer, String[] strArr) {
        ensureRunningOnMainThread();
        i iVar = this.accessibilityDelegate;
        if (iVar != null) {
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            f fVar = (f) ((Zg.a) iVar).f19319b;
            while (byteBuffer.hasRemaining()) {
                d b7 = fVar.b(byteBuffer.getInt());
                b7.f47529c = byteBuffer.getInt();
                b7.f47530d = f.d(byteBuffer, strArr);
                b7.f47531e = f.d(byteBuffer, strArr);
            }
        }
    }

    private void updateSemantics(ByteBuffer byteBuffer, String[] strArr, ByteBuffer[] byteBufferArr) {
        ensureRunningOnMainThread();
        i iVar = this.accessibilityDelegate;
        if (iVar != null) {
            Zg.a aVar = (Zg.a) iVar;
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            for (ByteBuffer byteBuffer2 : byteBufferArr) {
                byteBuffer2.order(ByteOrder.LITTLE_ENDIAN);
            }
            ((f) aVar.f19319b).l(byteBuffer, strArr, byteBufferArr);
        }
    }

    public boolean IsSurfaceControlEnabled() {
        return nativeIsSurfaceControlEnabled(this.nativeShellHolderId.longValue());
    }

    public void addEngineLifecycleListener(b bVar) {
        ensureRunningOnMainThread();
        this.engineLifecycleListeners.add(bVar);
    }

    public void addIsDisplayingFlutterUiListener(io.flutter.embedding.engine.renderer.j jVar) {
        ensureRunningOnMainThread();
        this.flutterUiDisplayListeners.add(jVar);
    }

    public void addResizingFlutterUiListener(k kVar) {
        ensureRunningOnMainThread();
        this.flutterUiResizeListeners.add(kVar);
    }

    public void applyTransactions() {
        q qVar = this.platformViewsController2;
        if (qVar == null) {
            throw new RuntimeException("");
        }
        qVar.a();
    }

    public void attachToNative() {
        ensureRunningOnMainThread();
        ensureNotAttachedToNative();
        this.shellHolderLock.writeLock().lock();
        try {
            this.nativeShellHolderId = Long.valueOf(performNativeAttach(this));
        } finally {
            this.shellHolderLock.writeLock().unlock();
        }
    }

    public void cleanupMessageData(long j10) {
        nativeCleanupMessageData(j10);
    }

    public String[] computePlatformResolvedLocale(String[] strArr) {
        Locale lookup;
        if (this.localizationPlugin == null) {
            return new String[0];
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < strArr.length; i10 += 3) {
            String str = strArr[i10];
            String str2 = strArr[i10 + 1];
            String str3 = strArr[i10 + 2];
            Locale.Builder builder = new Locale.Builder();
            if (!str.isEmpty()) {
                builder.setLanguage(str);
            }
            if (!str2.isEmpty()) {
                builder.setRegion(str2);
            }
            if (!str3.isEmpty()) {
                builder.setScript(str3);
            }
            arrayList.add(builder.build());
        }
        Th.a aVar = this.localizationPlugin;
        aVar.getClass();
        if (arrayList.isEmpty()) {
            lookup = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            LocaleList locales = aVar.f15826b.getResources().getConfiguration().getLocales();
            int size = locales.size();
            for (int i11 = 0; i11 < size; i11++) {
                Locale locale = locales.get(i11);
                String language = locale.getLanguage();
                if (!locale.getScript().isEmpty()) {
                    StringBuilder o3 = j0.f.o(language, "-");
                    o3.append(locale.getScript());
                    language = o3.toString();
                }
                if (!locale.getCountry().isEmpty()) {
                    StringBuilder o10 = j0.f.o(language, "-");
                    o10.append(locale.getCountry());
                    language = o10.toString();
                }
                arrayList2.add(new Locale.LanguageRange(language));
                arrayList2.add(new Locale.LanguageRange(locale.getLanguage()));
                arrayList2.add(new Locale.LanguageRange(locale.getLanguage() + "-*"));
            }
            lookup = Locale.lookup(arrayList2, arrayList);
            if (lookup == null) {
                lookup = (Locale) arrayList.get(0);
            }
        }
        return lookup == null ? new String[0] : new String[]{lookup.getLanguage(), lookup.getCountry(), lookup.getScript()};
    }

    public FlutterOverlaySurface createOverlaySurface() {
        ensureRunningOnMainThread();
        r rVar = this.platformViewsController;
        if (rVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position an overlay surface");
        }
        io.flutter.plugin.platform.d dVar = new io.flutter.plugin.platform.d(rVar.f47464d.getContext(), rVar.f47464d.getWidth(), rVar.f47464d.getHeight(), rVar.f47469i);
        int i10 = rVar.f47474p;
        rVar.f47474p = i10 + 1;
        rVar.n.put(i10, dVar);
        return new FlutterOverlaySurface(i10, dVar.getSurface());
    }

    public FlutterOverlaySurface createOverlaySurface2() {
        q qVar = this.platformViewsController2;
        if (qVar != null) {
            return qVar.b();
        }
        throw new RuntimeException("platformViewsController must be set before attempting to position an overlay surface");
    }

    public SurfaceControl.Transaction createTransaction() {
        q qVar = this.platformViewsController2;
        if (qVar == null) {
            throw new RuntimeException("");
        }
        SurfaceControl.Transaction h6 = AbstractC0071o.h();
        qVar.f47457l.add(h6);
        return h6;
    }

    public void deferredComponentInstallFailure(int i10, String str, boolean z5) {
        ensureRunningOnMainThread();
        nativeDeferredComponentInstallFailure(i10, str, z5);
    }

    public void destroyOverlaySurface2() {
        ensureRunningOnMainThread();
        q qVar = this.platformViewsController2;
        if (qVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
        }
        Surface surface = qVar.n;
        if (surface != null) {
            surface.release();
            qVar.n = null;
            qVar.f47458o = null;
        }
    }

    public void destroyOverlaySurfaces() {
        ensureRunningOnMainThread();
        r rVar = this.platformViewsController;
        if (rVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
        }
        rVar.c();
    }

    public void detachFromNativeAndReleaseResources() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        this.shellHolderLock.writeLock().lock();
        try {
            nativeDestroy(this.nativeShellHolderId.longValue());
            this.nativeShellHolderId = null;
        } finally {
            this.shellHolderLock.writeLock().unlock();
        }
    }

    public void dispatchEmptyPlatformMessage(String str, int i10) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            nativeDispatchEmptyPlatformMessage(this.nativeShellHolderId.longValue(), str, i10);
            return;
        }
        Log.w(TAG, "Tried to send a platform message to Flutter, but FlutterJNI was detached from native C++. Could not send. Channel: " + str + ". Response ID: " + i10);
    }

    public void dispatchPlatformMessage(String str, ByteBuffer byteBuffer, int i10, int i11) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            nativeDispatchPlatformMessage(this.nativeShellHolderId.longValue(), str, byteBuffer, i10, i11);
            return;
        }
        Log.w(TAG, "Tried to send a platform message to Flutter, but FlutterJNI was detached from native C++. Could not send. Channel: " + str + ". Response ID: " + i11);
    }

    public void dispatchPointerDataPacket(ByteBuffer byteBuffer, int i10) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeDispatchPointerDataPacket(this.nativeShellHolderId.longValue(), byteBuffer, i10);
    }

    public void dispatchSemanticsAction(int i10, io.flutter.view.c cVar) {
        dispatchSemanticsAction(i10, cVar, null);
    }

    public void endFrame2() {
        q qVar = this.platformViewsController2;
        if (qVar == null) {
            throw new RuntimeException("");
        }
        qVar.f();
    }

    public Bitmap getBitmap() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        return nativeGetBitmap(this.nativeShellHolderId.longValue());
    }

    public boolean getIsSoftwareRenderingEnabled() {
        return nativeGetIsSoftwareRenderingEnabled();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public float getScaledFontSize(float r7, int r8) {
        /*
            r6 = this;
            Rh.D r0 = r6.settingsChannel
            r1 = 0
            if (r0 != 0) goto L6
            goto L69
        L6:
            Bd.o r0 = r0.f14466a
            java.lang.Object r2 = r0.f1973b
            java.util.concurrent.ConcurrentLinkedQueue r2 = (java.util.concurrent.ConcurrentLinkedQueue) r2
            java.lang.Object r3 = r0.f1974c
            Rh.B r3 = (Rh.B) r3
            if (r3 != 0) goto L1a
            java.lang.Object r3 = r2.poll()
            Rh.B r3 = (Rh.B) r3
            r0.f1974c = r3
        L1a:
            java.lang.Object r3 = r0.f1974c
            Rh.B r3 = (Rh.B) r3
            if (r3 == 0) goto L2d
            int r4 = r3.f14464a
            if (r4 >= r8) goto L2d
            java.lang.Object r3 = r2.poll()
            Rh.B r3 = (Rh.B) r3
            r0.f1974c = r3
            goto L1a
        L2d:
            java.lang.String r2 = "Cannot find config with generation: "
            java.lang.String r4 = "SettingsChannel"
            if (r3 != 0) goto L49
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            r0.append(r8)
            java.lang.String r2 = ", after exhausting the queue."
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            android.util.Log.e(r4, r0)
        L47:
            r3 = r1
            goto L64
        L49:
            int r5 = r3.f14464a
            if (r5 == r8) goto L64
            java.lang.String r3 = ", the oldest config is now: "
            java.lang.StringBuilder r2 = j0.f.l(r8, r2, r3)
            java.lang.Object r0 = r0.f1974c
            Rh.B r0 = (Rh.B) r0
            int r0 = r0.f14464a
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            android.util.Log.e(r4, r0)
            goto L47
        L64:
            if (r3 != 0) goto L67
            goto L69
        L67:
            android.util.DisplayMetrics r1 = r3.f14465b
        L69:
            if (r1 != 0) goto L8a
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "getScaledFontSize called with configurationId "
            r7.<init>(r0)
            java.lang.String r8 = java.lang.String.valueOf(r8)
            r7.append(r8)
            java.lang.String r8 = ", which can't be found."
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            java.lang.String r8 = "FlutterJNI"
            android.util.Log.e(r8, r7)
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
            return r7
        L8a:
            r8 = 2
            float r7 = android.util.TypedValue.applyDimension(r8, r7, r1)
            float r8 = r1.density
            float r7 = r7 / r8
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.embedding.engine.FlutterJNI.getScaledFontSize(float, int):float");
    }

    public void handlePlatformMessage(String str, ByteBuffer byteBuffer, int i10, long j10) {
        Jh.f fVar;
        boolean z5;
        Jh.j jVar = this.platformMessageHandler;
        if (jVar == null) {
            nativeCleanupMessageData(j10);
            return;
        }
        Jh.i iVar = (Jh.i) jVar;
        synchronized (iVar.f8523d) {
            try {
                fVar = (Jh.f) iVar.f8521b.get(str);
                z5 = iVar.f8524e.get() && fVar == null;
                if (z5) {
                    if (!iVar.f8522c.containsKey(str)) {
                        iVar.f8522c.put(str, new LinkedList());
                    }
                    ((List) iVar.f8522c.get(str)).add(new Jh.d(j10, byteBuffer, i10));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z5) {
            return;
        }
        iVar.d(str, fVar, byteBuffer, i10, j10);
    }

    public void hideOverlaySurface2() {
        q qVar = this.platformViewsController2;
        if (qVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
        }
        qVar.c();
    }

    public void hidePlatformView2(int i10) {
        ensureRunningOnMainThread();
        q qVar = this.platformViewsController2;
        if (qVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to hide a platform view");
        }
        if (qVar.e(i10)) {
            ((Nh.b) qVar.f47455j.get(i10)).setVisibility(8);
        }
    }

    public void init(Context context, String[] strArr, String str, String str2, String str3, long j10, int i10) {
        if (initCalled) {
            Log.w(TAG, "FlutterJNI.init called more than once");
        }
        nativeInit(context, strArr, str, str2, str3, j10, i10);
        initCalled = true;
    }

    public void invokePlatformMessageEmptyResponseCallback(int i10) {
        this.shellHolderLock.readLock().lock();
        try {
            if (isAttached()) {
                nativeInvokePlatformMessageEmptyResponseCallback(this.nativeShellHolderId.longValue(), i10);
            } else {
                Log.w(TAG, "Tried to send a platform message response, but FlutterJNI was detached from native C++. Could not send. Response ID: " + i10);
            }
            this.shellHolderLock.readLock().unlock();
        } catch (Throwable th2) {
            this.shellHolderLock.readLock().unlock();
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v9, types: [io.flutter.embedding.engine.FlutterJNI] */
    public void invokePlatformMessageResponseCallback(int i10, ByteBuffer byteBuffer, int i11) {
        FlutterJNI flutterJNI;
        if (!byteBuffer.isDirect()) {
            throw new IllegalArgumentException("Expected a direct ByteBuffer.");
        }
        this.shellHolderLock.readLock().lock();
        try {
            flutterJNI = isAttached();
            try {
                if (flutterJNI != 0) {
                    FlutterJNI flutterJNI2 = this;
                    flutterJNI2.nativeInvokePlatformMessageResponseCallback(this.nativeShellHolderId.longValue(), i10, byteBuffer, i11);
                    flutterJNI = flutterJNI2;
                } else {
                    flutterJNI = this;
                    Log.w(TAG, "Tried to send a platform message response, but FlutterJNI was detached from native C++. Could not send. Response ID: " + i10);
                }
                flutterJNI.shellHolderLock.readLock().unlock();
            } catch (Throwable th2) {
                th = th2;
                Throwable th3 = th;
                flutterJNI.shellHolderLock.readLock().unlock();
                throw th3;
            }
        } catch (Throwable th4) {
            th = th4;
            flutterJNI = this;
        }
    }

    public boolean isAttached() {
        return this.nativeShellHolderId != null;
    }

    public boolean isCodePointEmoji(int i10) {
        return nativeFlutterTextUtilsIsEmoji(i10);
    }

    public boolean isCodePointEmojiModifier(int i10) {
        return nativeFlutterTextUtilsIsEmojiModifier(i10);
    }

    public boolean isCodePointEmojiModifierBase(int i10) {
        return nativeFlutterTextUtilsIsEmojiModifierBase(i10);
    }

    public boolean isCodePointRegionalIndicator(int i10) {
        return nativeFlutterTextUtilsIsRegionalIndicator(i10);
    }

    public boolean isCodePointVariantSelector(int i10) {
        return nativeFlutterTextUtilsIsVariationSelector(i10);
    }

    public void loadDartDeferredLibrary(int i10, String[] strArr) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeLoadDartDeferredLibrary(this.nativeShellHolderId.longValue(), i10, strArr);
    }

    public void loadLibrary(Context context) {
        String[] strArr;
        InputStream inputStream;
        InputStream inputStream2;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (loadLibraryCalled) {
            Log.w(TAG, "FlutterJNI.loadLibrary called more than once");
        }
        D3.d dVar = new D3.d(12);
        X x10 = new X(4);
        x10.f4421e = dVar;
        if (context == null) {
            throw new IllegalArgumentException("Given context is null");
        }
        x10.j("Beginning load of %s...", "flutter");
        io.sentry.hints.j jVar = (io.sentry.hints.j) x10.f4419c;
        HashSet hashSet = (HashSet) x10.f4418b;
        if (hashSet.contains("flutter")) {
            x10.j("%s already loaded previously!", "flutter");
        } else {
            Ve.a aVar = null;
            try {
                jVar.getClass();
                System.loadLibrary("flutter");
                hashSet.add("flutter");
                x10.j("%s (%s) was loaded normally!", "flutter", null);
            } catch (UnsatisfiedLinkError e10) {
                x10.j("Loading the library normally failed: %s", Log.getStackTraceString(e10));
                x10.j("%s (%s) was not loaded normally, re-linking...", "flutter", null);
                File i10 = x10.i(context);
                if (!i10.exists()) {
                    File dir = context.getDir("lib", 0);
                    File i11 = x10.i(context);
                    jVar.getClass();
                    File[] listFiles = dir.listFiles(new Za.b(System.mapLibraryName("flutter")));
                    if (listFiles != null) {
                        for (File file : listFiles) {
                            if (!file.getAbsolutePath().equals(i11.getAbsolutePath())) {
                                file.delete();
                            }
                        }
                    }
                    W4.f fVar = (W4.f) x10.f4420d;
                    String[] strArr2 = Build.SUPPORTED_ABIS;
                    if (strArr2.length <= 0) {
                        String str = Build.CPU_ABI2;
                        strArr2 = (str == null || str.length() == 0) ? new String[]{Build.CPU_ABI} : new String[]{Build.CPU_ABI, str};
                    }
                    String mapLibraryName = System.mapLibraryName("flutter");
                    fVar.getClass();
                    try {
                        Ve.a g8 = W4.f.g(context, strArr2, mapLibraryName, x10);
                        try {
                            if (g8 == null) {
                                try {
                                    strArr = W4.f.i(context, mapLibraryName);
                                } catch (Exception e11) {
                                    strArr = new String[]{e11.toString()};
                                }
                                throw new Za.a(mapLibraryName, strArr2, strArr);
                            }
                            ZipFile zipFile = (ZipFile) g8.f17033b;
                            int i12 = 0;
                            while (true) {
                                int i13 = i12 + 1;
                                if (i12 < 5) {
                                    x10.j("Found %s! Extracting...", mapLibraryName);
                                    try {
                                        if (i10.exists() || i10.createNewFile()) {
                                            try {
                                                inputStream2 = zipFile.getInputStream((ZipEntry) g8.f17034c);
                                            } catch (FileNotFoundException unused) {
                                                inputStream2 = null;
                                            } catch (IOException unused2) {
                                                inputStream2 = null;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                inputStream = null;
                                            }
                                            try {
                                                fileOutputStream2 = new FileOutputStream(i10);
                                                try {
                                                    try {
                                                        byte[] bArr = new byte[4096];
                                                        long j10 = 0;
                                                        while (true) {
                                                            int read = inputStream2.read(bArr);
                                                            if (read == -1) {
                                                                break;
                                                            }
                                                            fileOutputStream2.write(bArr, 0, read);
                                                            j10 += read;
                                                        }
                                                        fileOutputStream2.flush();
                                                        fileOutputStream2.getFD().sync();
                                                        if (j10 == i10.length()) {
                                                            W4.f.c(inputStream2);
                                                            W4.f.c(fileOutputStream2);
                                                            i10.setReadable(true, false);
                                                            i10.setExecutable(true, false);
                                                            i10.setWritable(true);
                                                            break;
                                                        }
                                                    } catch (FileNotFoundException | IOException unused3) {
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    inputStream = inputStream2;
                                                    fileOutputStream = fileOutputStream2;
                                                    W4.f.c(inputStream);
                                                    W4.f.c(fileOutputStream);
                                                    throw th;
                                                }
                                            } catch (FileNotFoundException unused4) {
                                                fileOutputStream2 = null;
                                                W4.f.c(inputStream2);
                                                W4.f.c(fileOutputStream2);
                                                i12 = i13;
                                            } catch (IOException unused5) {
                                                fileOutputStream2 = null;
                                                W4.f.c(inputStream2);
                                                W4.f.c(fileOutputStream2);
                                                i12 = i13;
                                            } catch (Throwable th4) {
                                                th = th4;
                                                inputStream = inputStream2;
                                                fileOutputStream = null;
                                                W4.f.c(inputStream);
                                                W4.f.c(fileOutputStream);
                                                throw th;
                                            }
                                            W4.f.c(inputStream2);
                                            W4.f.c(fileOutputStream2);
                                        }
                                    } catch (IOException unused6) {
                                    }
                                    i12 = i13;
                                } else if (((D3.d) x10.f4421e) != null) {
                                    lambda$loadLibrary$0("FATAL! Couldn't extract the library from the APK!");
                                }
                            }
                            try {
                                zipFile.close();
                            } catch (IOException unused7) {
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            aVar = g8;
                            if (aVar != null) {
                                try {
                                    ((ZipFile) aVar.f17033b).close();
                                } catch (IOException unused8) {
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                }
                String absolutePath = i10.getAbsolutePath();
                jVar.getClass();
                System.load(absolutePath);
                hashSet.add("flutter");
                x10.j("%s (%s) was re-linked!", "flutter", null);
            }
        }
        loadLibraryCalled = true;
    }

    public void markTextureFrameAvailable(long j10) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeMarkTextureFrameAvailable(this.nativeShellHolderId.longValue(), j10);
    }

    public void maybeResizeSurfaceView(int i10, int i11) {
        boolean z5;
        Iterator<k> it = this.flutterUiResizeListeners.iterator();
        while (it.hasNext()) {
            w wVar = ((u) it.next()).f6609a;
            View view = wVar.f6621f;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                boolean z6 = true;
                if (view.getHeight() != i11) {
                    layoutParams.height = i11;
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (view.getWidth() != i10) {
                    layoutParams.width = i10;
                } else {
                    z6 = z5;
                }
                if (z6) {
                    wVar.f6616a.set(false);
                    view.setLayoutParams(layoutParams);
                }
            } else {
                Log.e("FlutterView", "Flutter engine view not set.");
            }
        }
    }

    public void notifyLowMemoryWarning() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeNotifyLowMemoryWarning(this.nativeShellHolderId.longValue());
    }

    public void onBeginFrame() {
        ensureRunningOnMainThread();
        r rVar = this.platformViewsController;
        if (rVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to begin the frame");
        }
        rVar.f47477s.clear();
        rVar.f47478t.clear();
    }

    public void onDisplayOverlaySurface(int i10, int i11, int i12, int i13, int i14) {
        ensureRunningOnMainThread();
        r rVar = this.platformViewsController;
        if (rVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position an overlay surface");
        }
        SparseArray sparseArray = rVar.n;
        if (sparseArray.get(i10) == null) {
            throw new IllegalStateException(C.j(i10, "The overlay surface (id:", ") doesn't exist"));
        }
        if (rVar.f47476r && !rVar.f47475q) {
            rVar.f47464d.a();
            rVar.f47475q = true;
        }
        View view = (io.flutter.plugin.platform.d) sparseArray.get(i10);
        if (view.getParent() == null) {
            rVar.f47464d.addView(view);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i13, i14);
        layoutParams.leftMargin = i11;
        layoutParams.topMargin = i12;
        view.setLayoutParams(layoutParams);
        view.setVisibility(0);
        view.bringToFront();
        rVar.f47477s.add(Integer.valueOf(i10));
    }

    public void onDisplayPlatformView(int i10, int i11, int i12, int i13, int i14, int i15, int i16, FlutterMutatorsStack flutterMutatorsStack) {
        ensureRunningOnMainThread();
        r rVar = this.platformViewsController;
        if (rVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position a platform view");
        }
        if (rVar.f47476r && !rVar.f47475q) {
            rVar.f47464d.a();
            rVar.f47475q = true;
        }
        SparseArray sparseArray = rVar.m;
        SparseArray sparseArray2 = rVar.f47472l;
        io.flutter.plugin.platform.h hVar = (io.flutter.plugin.platform.h) sparseArray2.get(i10);
        if (hVar == null) {
            return;
        }
        if (sparseArray.get(i10) == null) {
            View view = hVar.getView();
            if (view == null) {
                throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
            }
            if (view.getParent() != null) {
                throw new IllegalStateException("The Android view returned from PlatformView#getView() was already added to a parent view.");
            }
            N n = rVar.f47463c;
            Nh.b bVar = new Nh.b(n, n.getResources().getDisplayMetrics().density, rVar.f47462b);
            bVar.setOnDescendantFocusChangeListener(new n(rVar, i10, 0));
            sparseArray.put(i10, bVar);
            view.setImportantForAccessibility(4);
            bVar.addView(view);
            rVar.f47464d.addView(bVar);
        }
        Nh.b bVar2 = (Nh.b) sparseArray.get(i10);
        bVar2.a(flutterMutatorsStack, i11, i12, i13, i14);
        bVar2.setVisibility(0);
        bVar2.bringToFront();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i15, i16);
        View view2 = ((io.flutter.plugin.platform.h) sparseArray2.get(i10)).getView();
        if (view2 != null) {
            view2.setLayoutParams(layoutParams);
            view2.bringToFront();
        }
        rVar.f47478t.add(Integer.valueOf(i10));
    }

    public void onDisplayPlatformView2(int i10, int i11, int i12, int i13, int i14, int i15, int i16, FlutterMutatorsStack flutterMutatorsStack) {
        ensureRunningOnMainThread();
        q qVar = this.platformViewsController2;
        if (qVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position a platform view");
        }
        if (qVar.e(i10)) {
            Nh.b bVar = (Nh.b) qVar.f47455j.get(i10);
            bVar.a(flutterMutatorsStack, i11, i12, i13, i14);
            bVar.setVisibility(0);
            bVar.bringToFront();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i15, i16);
            View view = ((io.flutter.plugin.platform.h) qVar.f47454i.get(i10)).getView();
            if (view != null) {
                view.setLayoutParams(layoutParams);
                view.bringToFront();
            }
        }
    }

    public void onEndFrame() {
        ensureRunningOnMainThread();
        r rVar = this.platformViewsController;
        if (rVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to end the frame");
        }
        boolean z5 = false;
        if (rVar.f47475q && rVar.f47478t.isEmpty()) {
            rVar.f47475q = false;
            rVar.f47464d.e(new p(18, rVar));
            return;
        }
        if (rVar.f47475q) {
            Hh.n nVar = rVar.f47464d.f6620e;
            if (nVar != null ? nVar.c() : false) {
                z5 = true;
            }
        }
        rVar.f(z5);
    }

    public void onFirstFrame() {
        ensureRunningOnMainThread();
        Iterator<io.flutter.embedding.engine.renderer.j> it = this.flutterUiDisplayListeners.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    public void onRenderingStopped() {
        ensureRunningOnMainThread();
        Iterator<io.flutter.embedding.engine.renderer.j> it = this.flutterUiDisplayListeners.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public void onSurfaceChanged(int i10, int i11) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSurfaceChanged(this.nativeShellHolderId.longValue(), i10, i11);
    }

    public void onSurfaceCreated(Surface surface) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSurfaceCreated(this.nativeShellHolderId.longValue(), surface);
    }

    public void onSurfaceDestroyed() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        onRenderingStopped();
        nativeSurfaceDestroyed(this.nativeShellHolderId.longValue());
    }

    public void onSurfaceWindowChanged(Surface surface) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSurfaceWindowChanged(this.nativeShellHolderId.longValue(), surface);
    }

    public void onVsync(long j10, long j11, long j12) {
        nativeOnVsync(j10, j11, j12);
    }

    public long performNativeAttach(FlutterJNI flutterJNI) {
        return nativeAttach(flutterJNI);
    }

    public void prefetchDefaultFontManager() {
        if (prefetchDefaultFontManagerCalled) {
            Log.w(TAG, "FlutterJNI.prefetchDefaultFontManager called more than once");
        }
        nativePrefetchDefaultFontManager();
        prefetchDefaultFontManagerCalled = true;
    }

    public void registerImageTexture(long j10, TextureRegistry$ImageConsumer textureRegistry$ImageConsumer, boolean z5) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeRegisterImageTexture(this.nativeShellHolderId.longValue(), j10, new WeakReference<>(textureRegistry$ImageConsumer), z5);
    }

    public void registerTexture(long j10, SurfaceTextureWrapper surfaceTextureWrapper) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeRegisterTexture(this.nativeShellHolderId.longValue(), j10, new WeakReference<>(surfaceTextureWrapper));
    }

    public void removeEngineLifecycleListener(b bVar) {
        ensureRunningOnMainThread();
        this.engineLifecycleListeners.remove(bVar);
    }

    public void removeIsDisplayingFlutterUiListener(io.flutter.embedding.engine.renderer.j jVar) {
        ensureRunningOnMainThread();
        this.flutterUiDisplayListeners.remove(jVar);
    }

    public void removeResizingFlutterUiListener(k kVar) {
        ensureRunningOnMainThread();
        this.flutterUiResizeListeners.remove(kVar);
    }

    public void requestDartDeferredLibrary(int i10) {
        Log.e(TAG, "No DeferredComponentManager found. Android setup must be completed before using split AOT deferred components.");
    }

    public void runBundleAndSnapshotFromLibrary(String str, String str2, String str3, AssetManager assetManager, List<String> list, long j10) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeRunBundleAndSnapshotFromLibrary(this.nativeShellHolderId.longValue(), str, str2, str3, assetManager, list, j10);
    }

    public void scheduleFrame() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeScheduleFrame(this.nativeShellHolderId.longValue());
    }

    public void setAccessibilityDelegate(i iVar) {
        ensureRunningOnMainThread();
        this.accessibilityDelegate = iVar;
    }

    public void setAccessibilityFeatures(int i10) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            setAccessibilityFeaturesInNative(i10);
        }
    }

    public void setAccessibilityFeaturesInNative(int i10) {
        nativeSetAccessibilityFeatures(this.nativeShellHolderId.longValue(), i10);
    }

    public void setAsyncWaitForVsyncDelegate(j jVar) {
        asyncWaitForVsyncDelegate = jVar;
    }

    public void setDeferredComponentManager(a aVar) {
        ensureRunningOnMainThread();
        if (aVar != null) {
            aVar.a();
        }
    }

    public void setLocalizationPlugin(Th.a aVar) {
        ensureRunningOnMainThread();
        this.localizationPlugin = aVar;
    }

    public void setPlatformMessageHandler(Jh.j jVar) {
        ensureRunningOnMainThread();
        this.platformMessageHandler = jVar;
    }

    public void setPlatformViewsController(r rVar) {
        ensureRunningOnMainThread();
        this.platformViewsController = rVar;
    }

    public void setPlatformViewsController2(q qVar) {
        ensureRunningOnMainThread();
        this.platformViewsController2 = qVar;
    }

    public void setRefreshRateFPS(float f6) {
        refreshRateFPS = f6;
        updateRefreshRate();
    }

    public void setSemanticsEnabled(boolean z5) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            setSemanticsEnabledInNative(z5);
        }
    }

    public void setSemanticsEnabledInNative(boolean z5) {
        nativeSetSemanticsEnabled(this.nativeShellHolderId.longValue(), z5);
    }

    public void setSemanticsTreeEnabled(boolean z5) {
        ensureRunningOnMainThread();
        i iVar = this.accessibilityDelegate;
        if (iVar == null || z5) {
            return;
        }
        f fVar = (f) ((Zg.a) iVar).f19319b;
        fVar.f47589g.clear();
        io.flutter.view.e eVar = fVar.f47591i;
        if (eVar != null) {
            fVar.h(eVar.f47560b, 65536);
        }
        fVar.f47591i = null;
        fVar.f47596p = null;
        AccessibilityEvent e10 = fVar.e(0, 2048);
        e10.setContentChangeTypes(1);
        fVar.i(e10);
    }

    public void setSettingsChannel(D d7) {
        ensureRunningOnMainThread();
        this.settingsChannel = d7;
    }

    public void setViewportMetrics(float f6, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, int[] iArr, int[] iArr2, int[] iArr3, int i25, int i26, int i27, int i28) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSetViewportMetrics(this.nativeShellHolderId.longValue(), f6, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, iArr, iArr2, iArr3, i25, i26, i27, i28);
    }

    public void showOverlaySurface2() {
        q qVar = this.platformViewsController2;
        if (qVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
        }
        qVar.g();
    }

    public FlutterJNI spawn(String str, String str2, String str3, List<String> list, long j10) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        FlutterJNI nativeSpawn = nativeSpawn(this.nativeShellHolderId.longValue(), str, str2, str3, list, j10);
        Long l10 = nativeSpawn.nativeShellHolderId;
        kotlin.jvm.internal.k.o((l10 == null || l10.longValue() == 0) ? false : true);
        return nativeSpawn;
    }

    public void swapTransactions() {
        q qVar = this.platformViewsController2;
        if (qVar == null) {
            throw new RuntimeException("");
        }
        qVar.h();
    }

    public void unregisterTexture(long j10) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeUnregisterTexture(this.nativeShellHolderId.longValue(), j10);
    }

    public void updateDisplayMetrics(int i10, float f6, float f10, float f11) {
        displayWidth = f6;
        displayHeight = f10;
        displayDensity = f11;
        if (loadLibraryCalled) {
            nativeUpdateDisplayMetrics(this.nativeShellHolderId.longValue());
        }
    }

    public void updateJavaAssetManager(AssetManager assetManager, String str) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeUpdateJavaAssetManager(this.nativeShellHolderId.longValue(), assetManager, str);
    }

    public void updateRefreshRate() {
        if (loadLibraryCalled) {
            nativeUpdateRefreshRate(refreshRateFPS);
        }
    }

    public void dispatchSemanticsAction(int i10, io.flutter.view.c cVar, Object obj) {
        ByteBuffer byteBuffer;
        int i11;
        ensureAttachedToNative();
        if (obj != null) {
            byteBuffer = t.INSTANCE.encodeMessage(obj);
            i11 = byteBuffer.position();
        } else {
            byteBuffer = null;
            i11 = 0;
        }
        dispatchSemanticsAction(i10, cVar.f47526a, byteBuffer, i11);
    }

    public void dispatchSemanticsAction(int i10, int i11, ByteBuffer byteBuffer, int i12) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeDispatchSemanticsAction(this.nativeShellHolderId.longValue(), i10, i11, byteBuffer, i12);
    }
}
