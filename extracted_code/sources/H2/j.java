package h2;

import Rd.A0;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Spanned;
import android.view.inputmethod.EditorInfo;
import i2.C3655b;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import y.C5264g;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: j, reason: collision with root package name */
    public static final Object f46084j = new Object();

    /* renamed from: k, reason: collision with root package name */
    public static volatile j f46085k;

    /* renamed from: a, reason: collision with root package name */
    public final ReentrantReadWriteLock f46086a;

    /* renamed from: b, reason: collision with root package name */
    public final C5264g f46087b;

    /* renamed from: c, reason: collision with root package name */
    public volatile int f46088c;

    /* renamed from: d, reason: collision with root package name */
    public final Handler f46089d;

    /* renamed from: e, reason: collision with root package name */
    public final C3539e f46090e;

    /* renamed from: f, reason: collision with root package name */
    public final InterfaceC3543i f46091f;

    /* renamed from: g, reason: collision with root package name */
    public final io.sentry.util.g f46092g;

    /* renamed from: h, reason: collision with root package name */
    public final int f46093h;

    /* renamed from: i, reason: collision with root package name */
    public final C3537c f46094i;

    public j(r rVar) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f46086a = reentrantReadWriteLock;
        this.f46088c = 3;
        InterfaceC3543i interfaceC3543i = rVar.f46111a;
        this.f46091f = interfaceC3543i;
        int i10 = rVar.f46112b;
        this.f46093h = i10;
        this.f46094i = rVar.f46113c;
        this.f46089d = new Handler(Looper.getMainLooper());
        this.f46087b = new C5264g(0);
        this.f46092g = new io.sentry.util.g(13);
        C3539e c3539e = new C3539e(this);
        this.f46090e = c3539e;
        reentrantReadWriteLock.writeLock().lock();
        if (i10 == 0) {
            try {
                this.f46088c = 0;
            } catch (Throwable th2) {
                this.f46086a.writeLock().unlock();
                throw th2;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (c() == 0) {
            try {
                interfaceC3543i.b(new C3538d(c3539e));
            } catch (Throwable th3) {
                f(th3);
            }
        }
    }

    public static j a() {
        j jVar;
        synchronized (f46084j) {
            jVar = f46085k;
            A0.l("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.", jVar != null);
        }
        return jVar;
    }

    public static boolean d() {
        return f46085k != null;
    }

    public final int b(CharSequence charSequence, int i10) {
        A0.l("Not initialized yet", c() == 1);
        A0.k(charSequence, "charSequence cannot be null");
        Bd.o oVar = this.f46090e.f46080b;
        oVar.getClass();
        if (i10 < 0 || i10 >= charSequence.length()) {
            return -1;
        }
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            w[] wVarArr = (w[]) spanned.getSpans(i10, i10 + 1, w.class);
            if (wVarArr.length > 0) {
                return spanned.getSpanStart(wVarArr[0]);
            }
        }
        return ((p) oVar.P(charSequence, Math.max(0, i10 - 16), Math.min(charSequence.length(), i10 + 16), Integer.MAX_VALUE, true, new p(i10))).f46100b;
    }

    public final int c() {
        this.f46086a.readLock().lock();
        try {
            return this.f46088c;
        } finally {
            this.f46086a.readLock().unlock();
        }
    }

    public final void e() {
        A0.l("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading", this.f46093h == 1);
        if (c() == 1) {
            return;
        }
        this.f46086a.writeLock().lock();
        try {
            if (this.f46088c == 0) {
                return;
            }
            this.f46088c = 0;
            this.f46086a.writeLock().unlock();
            C3539e c3539e = this.f46090e;
            j jVar = c3539e.f46079a;
            try {
                jVar.f46091f.b(new C3538d(c3539e));
            } catch (Throwable th2) {
                jVar.f(th2);
            }
        } finally {
            this.f46086a.writeLock().unlock();
        }
    }

    public final void f(Throwable th2) {
        ArrayList arrayList = new ArrayList();
        this.f46086a.writeLock().lock();
        try {
            this.f46088c = 2;
            arrayList.addAll(this.f46087b);
            this.f46087b.clear();
            this.f46086a.writeLock().unlock();
            this.f46089d.post(new RunnableC3542h(arrayList, this.f46088c, th2));
        } catch (Throwable th3) {
            this.f46086a.writeLock().unlock();
            throw th3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x009c A[Catch: all -> 0x007f, TryCatch #2 {all -> 0x007f, blocks: (B:78:0x0063, B:81:0x0068, B:83:0x006c, B:85:0x0079, B:32:0x008e, B:34:0x0096, B:36:0x0099, B:38:0x009c, B:40:0x00a8, B:41:0x00ab), top: B:77:0x0063 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.CharSequence g(int r12, int r13, int r14, java.lang.CharSequence r15) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h2.j.g(int, int, int, java.lang.CharSequence):java.lang.CharSequence");
    }

    public final void h(AbstractC3541g abstractC3541g) {
        A0.k(abstractC3541g, "initCallback cannot be null");
        this.f46086a.writeLock().lock();
        try {
            if (this.f46088c != 1 && this.f46088c != 2) {
                this.f46087b.add(abstractC3541g);
                this.f46086a.writeLock().unlock();
            }
            this.f46089d.post(new RunnableC3542h(Arrays.asList(abstractC3541g), this.f46088c, null));
            this.f46086a.writeLock().unlock();
        } catch (Throwable th2) {
            this.f46086a.writeLock().unlock();
            throw th2;
        }
    }

    public final void i(EditorInfo editorInfo) {
        if (c() != 1 || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        C3539e c3539e = this.f46090e;
        c3539e.getClass();
        Bundle bundle = editorInfo.extras;
        C3655b c3655b = (C3655b) c3539e.f46081c.f4418b;
        int a2 = c3655b.a(4);
        bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", a2 != 0 ? ((ByteBuffer) c3655b.f46662d).getInt(a2 + c3655b.f46659a) : 0);
        editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
    }
}
