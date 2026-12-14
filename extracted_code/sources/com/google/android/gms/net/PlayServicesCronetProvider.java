package com.google.android.gms.net;

import android.content.Context;
import android.os.Trace;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamite.DynamiteModule;
import java.util.Arrays;
import org.chromium.net.CronetEngine;
import org.chromium.net.CronetProvider;
import org.chromium.net.ExperimentalCronetEngine;
import org.chromium.net.ICronetEngineBuilder;

/* loaded from: classes.dex */
public class PlayServicesCronetProvider extends CronetProvider {
    private static final String NATIVE_CRONET_ENGINE_BUILDER_IMPL = "org.chromium.net.impl.NativeCronetEngineBuilderImpl";
    private static final String TAG = "PlayServicesCronet";

    public PlayServicesCronetProvider(Context context) {
        super(context);
    }

    private static Class<? extends ICronetEngineBuilder> subclassNativeCronetEngine(ClassLoader classLoader) throws ClassNotFoundException {
        try {
            return classLoader.loadClass(NATIVE_CRONET_ENGINE_BUILDER_IMPL).asSubclass(ICronetEngineBuilder.class);
        } catch (ClassCastException e10) {
            throw new IllegalStateException(String.format("Failed to subclass native cronet engine!, NativeCronetEngineBuilderImpl Classloader: %s, ICronetEngineBuilder Classloader: %s", classLoader, ICronetEngineBuilder.class.getClassLoader()), e10);
        }
    }

    private void tryToInstallCronetProvider() {
        try {
            a.b(this.mContext);
        } catch (com.google.android.gms.common.b unused) {
            Log.isLoggable(TAG, 4);
        } catch (com.google.android.gms.common.c unused2) {
            Log.isLoggable(TAG, 4);
        }
    }

    @Override // org.chromium.net.CronetProvider
    public CronetEngine.Builder createBuilder() {
        DynamiteModule dynamiteModule;
        CronetEngine.Builder builder;
        Trace.beginSection("GMS PlayServicesCronetProvider#createBuilder");
        try {
            try {
                try {
                    a.b(this.mContext);
                    try {
                        c cVar = new c(this.mContext, 37402, 0.01f);
                        try {
                            HttpEngineProviderSingleton httpEngineProviderSingleton = HttpEngineProviderSingleton.getInstance(this.mContext);
                            if (httpEngineProviderSingleton.shouldUseHttpEngine()) {
                                builder = httpEngineProviderSingleton.getHttpEngineProvider().createBuilder();
                                cVar.f30888f = 0;
                                cVar.close();
                            } else {
                                synchronized (a.f30875b) {
                                    dynamiteModule = a.f30876c;
                                }
                                ExperimentalCronetEngine.Builder builder2 = new ExperimentalCronetEngine.Builder(subclassNativeCronetEngine((ClassLoader) Preconditions.checkNotNull(((DynamiteModule) Preconditions.checkNotNull(dynamiteModule)).getModuleContext().getClassLoader())).getConstructor(Context.class).newInstance(this.mContext));
                                cVar.f30888f = 0;
                                cVar.close();
                                Preconditions.checkNotNull(builder2, "The value of the constructed builder should never be null");
                                builder = builder2;
                            }
                            Trace.endSection();
                            return builder;
                        } catch (Throwable th2) {
                            try {
                                cVar.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } catch (ReflectiveOperationException e10) {
                        throw new RuntimeException("Unable to construct the implementation of the Cronet Engine Builder: org.chromium.net.impl.NativeCronetEngineBuilderImpl", e10);
                    }
                } catch (Throwable th4) {
                    try {
                        Trace.endSection();
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                    throw th4;
                }
            } catch (com.google.android.gms.common.c e11) {
                throw new IllegalStateException("Google Play Services Cronet provider is not enabled. Call com.google.android.gms.net.CronetProviderInstaller.installIfNeeded(Context) to enable it.", e11);
            }
        } catch (com.google.android.gms.common.b e12) {
            throw new IllegalStateException("Google Play Services Cronet provider is unavailable on this device.", e12);
        }
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof PlayServicesCronetProvider) && this.mContext.equals(((PlayServicesCronetProvider) obj).mContext);
        }
        return true;
    }

    @Override // org.chromium.net.CronetProvider
    public String getName() {
        return "Google-Play-Services-Cronet-Provider";
    }

    @Override // org.chromium.net.CronetProvider
    public String getVersion() {
        String str;
        HttpEngineProviderSingleton httpEngineProviderSingleton = HttpEngineProviderSingleton.getInstance(this.mContext);
        if (httpEngineProviderSingleton.shouldUseHttpEngine()) {
            return httpEngineProviderSingleton.getHttpEngineProvider().getVersion();
        }
        tryToInstallCronetProvider();
        synchronized (a.f30875b) {
            str = a.f30877d;
        }
        return str;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{PlayServicesCronetProvider.class, this.mContext});
    }

    @Override // org.chromium.net.CronetProvider
    public boolean isEnabled() {
        if (HttpEngineProviderSingleton.getInstance(this.mContext).shouldUseHttpEngine()) {
            return true;
        }
        tryToInstallCronetProvider();
        return a.a();
    }
}
