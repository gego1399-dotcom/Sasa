package Jm;

import Km.m;
import Ol.l;
import android.media.AudioManager;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.i;

/* loaded from: classes4.dex */
public final /* synthetic */ class d extends i implements Function2 {
    public d(Object obj) {
        super(2, 0, e.class, obj, "globalMethodHandler", "globalMethodHandler(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MethodCall p02 = (MethodCall) obj;
        MethodChannel.Result p1 = (MethodChannel.Result) obj2;
        Intrinsics.d(p02, "p0");
        Intrinsics.d(p1, "p1");
        e eVar = (e) this.receiver;
        ConcurrentHashMap concurrentHashMap = eVar.f8638e;
        String str = p02.f47337a;
        if (str != null) {
            switch (str.hashCode()) {
                case -1630329231:
                    if (str.equals("emitLog")) {
                        String str2 = (String) p02.a("message");
                        if (str2 == null) {
                            throw new IllegalStateException("message is required");
                        }
                        eVar.b(str2);
                        p1.success(1);
                        return Unit.INSTANCE;
                    }
                    break;
                case 3237136:
                    if (str.equals("init")) {
                        Collection values = concurrentHashMap.values();
                        Intrinsics.c(values, "<get-values>(...)");
                        Iterator it = values.iterator();
                        while (it.hasNext()) {
                            ((m) it.next()).c();
                        }
                        concurrentHashMap.clear();
                        p1.success(1);
                        return Unit.INSTANCE;
                    }
                    break;
                case 910310901:
                    if (str.equals("emitError")) {
                        String str3 = (String) p02.a("code");
                        if (str3 == null) {
                            throw new IllegalStateException("code is required");
                        }
                        String str4 = (String) p02.a("message");
                        if (str4 == null) {
                            throw new IllegalStateException("message is required");
                        }
                        f fVar = eVar.f8634a;
                        if (fVar == null) {
                            Intrinsics.k("globalEvents");
                            throw null;
                        }
                        Sh.h hVar = fVar.f8641b;
                        if (hVar != null) {
                            hVar.error(str3, str4, null);
                        }
                        p1.success(1);
                        return Unit.INSTANCE;
                    }
                    break;
                case 1902436987:
                    if (str.equals("setAudioContext")) {
                        AudioManager a2 = eVar.a();
                        a2.setMode(eVar.f8639f.f8631f);
                        a2.setSpeakerphoneOn(eVar.f8639f.f8626a);
                        eVar.f8639f = l.i(p02);
                        p1.success(1);
                        return Unit.INSTANCE;
                    }
                    break;
            }
        }
        p1.notImplemented();
        return Unit.INSTANCE;
    }
}
