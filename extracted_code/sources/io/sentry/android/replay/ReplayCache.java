package io.sentry.android.replay;

import Rd.A0;
import al.C1208a;
import com.huawei.hms.framework.common.ContainerUtils;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.protocol.SentryId;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* loaded from: classes4.dex */
public final class ReplayCache implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final SentryOptions f48738a;

    /* renamed from: b, reason: collision with root package name */
    public final SentryId f48739b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f48740c;

    /* renamed from: d, reason: collision with root package name */
    public final AutoClosableReentrantLock f48741d;

    /* renamed from: e, reason: collision with root package name */
    public final AutoClosableReentrantLock f48742e;

    /* renamed from: f, reason: collision with root package name */
    public R9.b f48743f;

    /* renamed from: g, reason: collision with root package name */
    public final Lazy f48744g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f48745h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedHashMap f48746i;

    /* renamed from: j, reason: collision with root package name */
    public final Lazy f48747j;

    public ReplayCache(SentryOptions options, SentryId replayId) {
        Intrinsics.d(options, "options");
        Intrinsics.d(replayId, "replayId");
        this.f48738a = options;
        this.f48739b = replayId;
        this.f48740c = new AtomicBoolean(false);
        this.f48741d = new AutoClosableReentrantLock();
        this.f48742e = new AutoClosableReentrantLock();
        this.f48744g = LazyKt.lazy(new k(this, 1));
        this.f48745h = new ArrayList();
        this.f48746i = new LinkedHashMap();
        this.f48747j = LazyKt.lazy(new k(this, 0));
    }

    public final void a(File screenshot, long j10, String str) {
        Intrinsics.d(screenshot, "screenshot");
        m mVar = new m(screenshot, j10, str);
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48742e;
        autoClosableReentrantLock.a();
        try {
            this.f48745h.add(mVar);
            Unit unit = Unit.INSTANCE;
            A0.n(autoClosableReentrantLock, null);
        } finally {
        }
    }

    public final void b(File file) {
        SentryOptions sentryOptions = this.f48738a;
        try {
            if (file.delete()) {
                return;
            }
            sentryOptions.getLogger().n(SentryLevel.ERROR, "Failed to delete replay frame: %s", file.getAbsolutePath());
        } catch (Throwable th2) {
            sentryOptions.getLogger().h(SentryLevel.ERROR, th2, "Failed to delete replay frame: %s", file.getAbsolutePath());
        }
    }

    public final File c() {
        return (File) this.f48744g.getValue();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        AtomicBoolean atomicBoolean = this.f48740c;
        try {
            R9.b bVar = this.f48743f;
            if (bVar != null) {
                bVar.d();
            }
            this.f48743f = null;
            atomicBoolean.set(true);
        } catch (Throwable th2) {
            atomicBoolean.set(true);
            throw th2;
        }
    }

    public final void d(String str, String str2) {
        File file;
        File file2;
        Lazy lazy = this.f48747j;
        LinkedHashMap linkedHashMap = this.f48746i;
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48741d;
        autoClosableReentrantLock.a();
        try {
            if (this.f48740c.get()) {
                A0.n(autoClosableReentrantLock, null);
                return;
            }
            File file3 = (File) lazy.getValue();
            if ((file3 == null || !file3.exists()) && (file = (File) lazy.getValue()) != null) {
                file.createNewFile();
            }
            if (linkedHashMap.isEmpty() && (file2 = (File) lazy.getValue()) != null) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file2), kotlin.text.a.f50919a), JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE);
                try {
                    Iterator it = ((C1208a) al.m.b2(new al.r(3, bufferedReader))).iterator();
                    while (it.hasNext()) {
                        List Q12 = StringsKt.Q1((String) it.next(), new String[]{ContainerUtils.KEY_VALUE_DELIMITER}, 2, 2);
                        Pair pair = new Pair((String) Q12.get(0), (String) Q12.get(1));
                        linkedHashMap.put(pair.getFirst(), pair.getSecond());
                    }
                    bufferedReader.close();
                } finally {
                }
            }
            if (str2 == null) {
                linkedHashMap.remove(str);
            } else {
                linkedHashMap.put(str, str2);
            }
            File file4 = (File) lazy.getValue();
            if (file4 != null) {
                Set entrySet = linkedHashMap.entrySet();
                Intrinsics.c(entrySet, "<get-entries>(...)");
                FilesKt.g0(file4, CollectionsKt.T(entrySet, "\n", null, null, C3839d.f48819e, 30));
                Unit unit = Unit.INSTANCE;
            }
            A0.n(autoClosableReentrantLock, null);
        } finally {
        }
    }

    public final String e(long j10) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48742e;
        autoClosableReentrantLock.a();
        try {
            CollectionsKt.k0(this.f48745h, new l(j10, this, objectRef));
            A0.n(autoClosableReentrantLock, null);
            return (String) objectRef.f50892a;
        } finally {
        }
    }
}
