package Jm;

import Km.m;
import Ol.l;
import Sh.j;
import com.huawei.hms.flutter.map.constants.Param;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.io.FileNotFoundException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.i;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final /* synthetic */ class c extends i implements Function2 {
    public c(Object obj) {
        super(2, 0, e.class, obj, "methodHandler", "methodHandler(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Km.g gVar;
        Km.g gVar2;
        Km.g gVar3;
        Km.g gVar4;
        Km.g gVar5;
        MethodCall p02 = (MethodCall) obj;
        MethodChannel.Result p1 = (MethodChannel.Result) obj2;
        Intrinsics.d(p02, "p0");
        Intrinsics.d(p1, "p1");
        e eVar = (e) this.receiver;
        boolean z5 = true;
        ConcurrentHashMap concurrentHashMap = eVar.f8638e;
        Object a2 = p02.a("playerId");
        String str = p02.f47337a;
        String str2 = (String) a2;
        if (str2 != null) {
            Object obj3 = null;
            h valueOf = null;
            g valueOf2 = null;
            obj3 = null;
            if (Intrinsics.areEqual(str, "create")) {
                Sh.f fVar = eVar.f8636c;
                if (fVar == null) {
                    Intrinsics.k("binaryMessenger");
                    throw null;
                }
                f fVar2 = new f(new j(fVar, "xyz.luan/audioplayers/events/".concat(str2)));
                a b7 = a.b(eVar.f8639f);
                Ae.d dVar = eVar.f8637d;
                if (dVar == null) {
                    Intrinsics.k("soundPoolManager");
                    throw null;
                }
                concurrentHashMap.put(str2, new m(eVar, fVar2, b7, dVar));
                p1.success(1);
            } else {
                m mVar = (m) concurrentHashMap.get(str2);
                if (mVar == null) {
                    throw new IllegalStateException("Player has not yet been created or has already been disposed.");
                }
                if (str != null) {
                    try {
                        switch (str.hashCode()) {
                            case -1757019252:
                                if (!str.equals("getCurrentPosition")) {
                                    break;
                                } else {
                                    if (mVar.m && (gVar = mVar.f9389e) != null) {
                                        obj3 = gVar.getCurrentPosition();
                                    }
                                    p1.success(obj3);
                                    break;
                                }
                            case -1722943962:
                                if (!str.equals("setPlayerMode")) {
                                    break;
                                } else {
                                    String str3 = (String) p02.a("playerMode");
                                    if (str3 != null) {
                                        valueOf2 = g.valueOf(l.e0((String) CollectionsKt.V(StringsKt.R1(str3, new char[]{'.'}))));
                                    }
                                    if (valueOf2 == null) {
                                        throw new IllegalStateException("playerMode is required");
                                    }
                                    mVar.l(valueOf2);
                                    p1.success(1);
                                    break;
                                }
                            case -1660487654:
                                if (!str.equals("setBalance")) {
                                    break;
                                } else {
                                    Double d7 = (Double) p02.a("balance");
                                    if (d7 == null) {
                                        throw new IllegalStateException("balance is required");
                                    }
                                    float doubleValue = (float) d7.doubleValue();
                                    if (mVar.f9392h != doubleValue) {
                                        mVar.f9392h = doubleValue;
                                        if (!mVar.f9396l && (gVar2 = mVar.f9389e) != null) {
                                            m.o(gVar2, mVar.f9391g, doubleValue);
                                        }
                                    }
                                    p1.success(1);
                                    break;
                                }
                                break;
                            case -1630329231:
                                if (!str.equals("emitLog")) {
                                    break;
                                } else {
                                    String str4 = (String) p02.a("message");
                                    if (str4 == null) {
                                        throw new IllegalStateException("message is required");
                                    }
                                    mVar.g(str4);
                                    p1.success(1);
                                    break;
                                }
                            case -934426579:
                                if (!str.equals("resume")) {
                                    break;
                                } else {
                                    if (!mVar.n && !mVar.f9396l) {
                                        mVar.n = true;
                                        if (mVar.f9389e == null) {
                                            Km.g b8 = mVar.b();
                                            mVar.f9389e = b8;
                                            Lm.c cVar = mVar.f9390f;
                                            if (cVar != null) {
                                                b8.p0(cVar);
                                                mVar.a(b8);
                                            }
                                        } else if (mVar.m) {
                                            mVar.j();
                                        }
                                    }
                                    p1.success(1);
                                    break;
                                }
                                break;
                            case -402284771:
                                if (!str.equals("setPlaybackRate")) {
                                    break;
                                } else {
                                    Double d8 = (Double) p02.a("playbackRate");
                                    if (d8 == null) {
                                        throw new IllegalStateException("playbackRate is required");
                                    }
                                    float doubleValue2 = (float) d8.doubleValue();
                                    if (mVar.f9393i != doubleValue2) {
                                        mVar.f9393i = doubleValue2;
                                        if (mVar.n && (gVar3 = mVar.f9389e) != null) {
                                            gVar3.y0(doubleValue2);
                                        }
                                    }
                                    p1.success(1);
                                    break;
                                }
                                break;
                            case -159032046:
                                if (!str.equals("setSourceUrl")) {
                                    break;
                                } else {
                                    String str5 = (String) p02.a("url");
                                    if (str5 == null) {
                                        throw new IllegalStateException("url is required");
                                    }
                                    Boolean bool = (Boolean) p02.a("isLocal");
                                    try {
                                        mVar.n(new Lm.d(str5, bool != null ? bool.booleanValue() : false));
                                        p1.success(1);
                                        break;
                                    } catch (FileNotFoundException e10) {
                                        p1.error("AndroidAudioError", "Failed to set source. For troubleshooting, see: https://github.com/bluefireteam/audioplayers/blob/main/troubleshooting.md", e10);
                                        break;
                                    }
                                }
                            case 3526264:
                                if (!str.equals("seek")) {
                                    break;
                                } else {
                                    Integer num = (Integer) p02.a(Param.POSITION);
                                    if (num == null) {
                                        throw new IllegalStateException("position is required");
                                    }
                                    mVar.k(num.intValue());
                                    p1.success(1);
                                    break;
                                }
                            case 3540994:
                                if (!str.equals("stop")) {
                                    break;
                                } else {
                                    mVar.p();
                                    p1.success(1);
                                    break;
                                }
                            case 85887754:
                                if (!str.equals("getDuration")) {
                                    break;
                                } else {
                                    p1.success(mVar.d());
                                    break;
                                }
                            case 106440182:
                                if (!str.equals("pause")) {
                                    break;
                                } else {
                                    mVar.h();
                                    p1.success(1);
                                    break;
                                }
                            case 670514716:
                                if (!str.equals("setVolume")) {
                                    break;
                                } else {
                                    Double d10 = (Double) p02.a("volume");
                                    if (d10 == null) {
                                        throw new IllegalStateException("volume is required");
                                    }
                                    float doubleValue3 = (float) d10.doubleValue();
                                    if (mVar.f9391g != doubleValue3) {
                                        mVar.f9391g = doubleValue3;
                                        if (!mVar.f9396l && (gVar4 = mVar.f9389e) != null) {
                                            m.o(gVar4, doubleValue3, mVar.f9392h);
                                        }
                                    }
                                    p1.success(1);
                                    break;
                                }
                                break;
                            case 910310901:
                                if (!str.equals("emitError")) {
                                    break;
                                } else {
                                    String str6 = (String) p02.a("code");
                                    if (str6 == null) {
                                        throw new IllegalStateException("code is required");
                                    }
                                    String str7 = (String) p02.a("message");
                                    if (str7 == null) {
                                        throw new IllegalStateException("message is required");
                                    }
                                    mVar.f(str6, str7, null);
                                    p1.success(1);
                                    break;
                                }
                            case 1090594823:
                                if (!str.equals("release")) {
                                    break;
                                } else {
                                    mVar.i();
                                    p1.success(1);
                                    break;
                                }
                            case 1671767583:
                                if (!str.equals("dispose")) {
                                    break;
                                } else {
                                    mVar.c();
                                    concurrentHashMap.remove(str2);
                                    p1.success(1);
                                    break;
                                }
                            case 1771699022:
                                if (!str.equals("setSourceBytes")) {
                                    break;
                                } else {
                                    byte[] bArr = (byte[]) p02.a("bytes");
                                    if (bArr == null) {
                                        throw new IllegalStateException("bytes are required");
                                    }
                                    mVar.n(new Lm.b(bArr));
                                    p1.success(1);
                                    break;
                                }
                            case 1902436987:
                                if (!str.equals("setAudioContext")) {
                                    break;
                                } else {
                                    mVar.q(l.i(p02));
                                    p1.success(1);
                                    break;
                                }
                            case 2096116872:
                                if (!str.equals("setReleaseMode")) {
                                    break;
                                } else {
                                    String str8 = (String) p02.a("releaseMode");
                                    if (str8 != null) {
                                        valueOf = h.valueOf(l.e0((String) CollectionsKt.V(StringsKt.R1(str8, new char[]{'.'}))));
                                    }
                                    if (valueOf == null) {
                                        throw new IllegalStateException("releaseMode is required");
                                    }
                                    if (mVar.f9394j != valueOf) {
                                        mVar.f9394j = valueOf;
                                        if (!mVar.f9396l && (gVar5 = mVar.f9389e) != null) {
                                            if (valueOf != h.f8645b) {
                                                z5 = false;
                                            }
                                            gVar5.L(z5);
                                        }
                                    }
                                    p1.success(1);
                                    break;
                                }
                                break;
                        }
                    } catch (Exception e11) {
                        p1.error("AndroidAudioError", e11.getMessage(), e11);
                    }
                }
                p1.notImplemented();
            }
        }
        return Unit.INSTANCE;
    }
}
