package com.deliveryhero.adtechsdk.presentation;

import C2.A;
import C2.AbstractC0209b;
import C2.C0223p;
import C2.P;
import I2.C0497o;
import I2.C0503v;
import I2.I;
import I2.m0;
import I2.r0;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.PlayerView;
import c3.AbstractC1557a;
import c3.InterfaceC1549B;
import c3.h0;
import com.deliveryhero.adtechsdk.DisplayAd;
import com.deliveryhero.adtechsdk.di.MediaSourceFactoryProvider;
import com.deliveryhero.adtechsdk.di.VideoServices;
import com.deliveryhero.adtechsdk.domain.model.Media;
import com.deliveryhero.adtechsdk.domain.model.StoryMedia;
import com.deliveryhero.adtechsdk.domain.model.VideoMedia;
import com.deliveryhero.adtechsdk.infrastructure.logging.AdtechSDKLogger;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import dl.G;
import dl.J;
import dl.W;
import f3.C3268i;
import f3.C3269j;
import hd.l0;
import il.o;
import io.sentry.SentryEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import ji.y;
import kl.C4061e;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import z2.C5373B;
import z2.C5379e;
import z2.C5384j;
import z2.C5398y;
import z2.H;
import z2.K;
import z2.M;
import z2.Q;
import z2.Y;
import z2.c0;
import za.f;

@Metadata(d1 = {"\u0000\u008e\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 í\u00012\u00020\u0001:\u0002í\u0001BE\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001bH\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001fH\u0017¢\u0006\u0004\b\u001d\u0010!J\u001d\u0010$\u001a\u00020\u00142\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001b0\"H\u0017¢\u0006\u0004\b$\u0010%J%\u0010$\u001a\u00020\u00142\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001b0\"2\u0006\u0010&\u001a\u00020\u000eH\u0017¢\u0006\u0004\b$\u0010'J-\u0010$\u001a\u00020\u00142\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001b0\"2\u0006\u0010)\u001a\u00020(2\u0006\u0010 \u001a\u00020\u001fH\u0017¢\u0006\u0004\b$\u0010*J\u0017\u0010+\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001bH\u0017¢\u0006\u0004\b+\u0010\u001eJ\u001f\u0010+\u001a\u00020\u00142\u0006\u0010,\u001a\u00020(2\u0006\u0010\u001c\u001a\u00020\u001bH\u0017¢\u0006\u0004\b+\u0010-J\u001f\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u001d\u0010.J\u001d\u0010/\u001a\u00020\u00142\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001b0\"H\u0017¢\u0006\u0004\b/\u0010%J%\u0010/\u001a\u00020\u00142\u0006\u0010,\u001a\u00020(2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001b0\"H\u0017¢\u0006\u0004\b/\u00100J\u001f\u00103\u001a\u00020\u00142\u0006\u00101\u001a\u00020(2\u0006\u00102\u001a\u00020(H\u0017¢\u0006\u0004\b3\u00104J'\u00106\u001a\u00020\u00142\u0006\u00101\u001a\u00020(2\u0006\u00102\u001a\u00020(2\u0006\u00105\u001a\u00020(H\u0017¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\u00142\u0006\u0010,\u001a\u00020(H\u0017¢\u0006\u0004\b8\u00109J\u001f\u0010:\u001a\u00020\u00142\u0006\u00101\u001a\u00020(2\u0006\u00102\u001a\u00020(H\u0017¢\u0006\u0004\b:\u00104J\u000f\u0010;\u001a\u00020\u0014H\u0017¢\u0006\u0004\b;\u0010\u001aJ\u001f\u0010<\u001a\u00020\u00142\u0006\u0010,\u001a\u00020(2\u0006\u0010\u001c\u001a\u00020\u001bH\u0017¢\u0006\u0004\b<\u0010-J-\u0010=\u001a\u00020\u00142\u0006\u00101\u001a\u00020(2\u0006\u00102\u001a\u00020(2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001b0\"H\u0017¢\u0006\u0004\b=\u0010>J\u0015\u0010A\u001a\u00070?¢\u0006\u0002\b@H\u0096\u0001¢\u0006\u0004\bA\u0010BJ\u001d\u0010E\u001a\u00020\u00142\u000b\u0010D\u001a\u00070C¢\u0006\u0002\b@H\u0096\u0001¢\u0006\u0004\bE\u0010FJ\u001d\u0010G\u001a\u00020\u00142\u000b\u0010D\u001a\u00070C¢\u0006\u0002\b@H\u0096\u0001¢\u0006\u0004\bG\u0010FJ\u0018\u0010H\u001a\u00020\u000e2\u0006\u0010D\u001a\u00020(H\u0096\u0001¢\u0006\u0004\bH\u0010IJ\u0010\u0010J\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\bJ\u0010KJ\u0015\u0010M\u001a\u00070L¢\u0006\u0002\b@H\u0096\u0001¢\u0006\u0004\bM\u0010NJ\u0010\u0010O\u001a\u00020\u0014H\u0096\u0001¢\u0006\u0004\bO\u0010\u001aJ\u0010\u0010P\u001a\u00020(H\u0096\u0001¢\u0006\u0004\bP\u0010QJ\u0010\u0010R\u001a\u00020(H\u0096\u0001¢\u0006\u0004\bR\u0010QJ\u0010\u0010S\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\bS\u0010KJ\u0017\u0010U\u001a\t\u0018\u00010T¢\u0006\u0002\b@H\u0096\u0001¢\u0006\u0004\bU\u0010VJ\u0010\u0010W\u001a\u00020\u0014H\u0096\u0001¢\u0006\u0004\bW\u0010\u001aJ\u0010\u0010X\u001a\u00020\u0014H\u0096\u0001¢\u0006\u0004\bX\u0010\u001aJ\u0018\u0010Y\u001a\u00020\u00142\u0006\u0010D\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\bY\u0010ZJ\u0010\u0010[\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\b[\u0010KJ\u0018\u0010\\\u001a\u00020\u00142\u0006\u0010D\u001a\u00020(H\u0096\u0001¢\u0006\u0004\b\\\u00109J\u0010\u0010]\u001a\u00020(H\u0096\u0001¢\u0006\u0004\b]\u0010QJ\u0018\u0010^\u001a\u00020\u00142\u0006\u0010D\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\b^\u0010ZJ\u0010\u0010_\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\b_\u0010KJ\u0010\u0010`\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\b`\u0010KJ\u0010\u0010a\u001a\u00020\u0014H\u0096\u0001¢\u0006\u0004\ba\u0010\u001aJ\u0018\u0010a\u001a\u00020\u00142\u0006\u0010D\u001a\u00020(H\u0096\u0001¢\u0006\u0004\ba\u00109J\u0018\u0010b\u001a\u00020\u00142\u0006\u0010D\u001a\u00020\u001fH\u0096\u0001¢\u0006\u0004\bb\u0010cJ \u0010b\u001a\u00020\u00142\u0006\u0010D\u001a\u00020(2\u0006\u0010d\u001a\u00020\u001fH\u0096\u0001¢\u0006\u0004\bb\u0010eJ\u0010\u0010f\u001a\u00020\u001fH\u0096\u0001¢\u0006\u0004\bf\u0010gJ\u0010\u0010h\u001a\u00020\u0014H\u0096\u0001¢\u0006\u0004\bh\u0010\u001aJ\u0010\u0010i\u001a\u00020\u001fH\u0096\u0001¢\u0006\u0004\bi\u0010gJ\u0010\u0010j\u001a\u00020\u0014H\u0096\u0001¢\u0006\u0004\bj\u0010\u001aJ\u0010\u0010k\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\bk\u0010KJ\u0010\u0010l\u001a\u00020\u0014H\u0096\u0001¢\u0006\u0004\bl\u0010\u001aJ\u0010\u0010m\u001a\u00020\u001fH\u0096\u0001¢\u0006\u0004\bm\u0010gJ\u0010\u0010n\u001a\u00020\u0014H\u0096\u0001¢\u0006\u0004\bn\u0010\u001aJ\u0010\u0010o\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\bo\u0010KJ\u0010\u0010p\u001a\u00020\u0014H\u0096\u0001¢\u0006\u0004\bp\u0010\u001aJ\u0010\u0010q\u001a\u00020\u0014H\u0096\u0001¢\u0006\u0004\bq\u0010\u001aJ\u001d\u0010s\u001a\u00020\u00142\u000b\u0010D\u001a\u00070r¢\u0006\u0002\b@H\u0096\u0001¢\u0006\u0004\bs\u0010tJ\u0018\u0010v\u001a\u00020\u00142\u0006\u0010D\u001a\u00020uH\u0096\u0001¢\u0006\u0004\bv\u0010wJ\u0015\u0010x\u001a\u00070r¢\u0006\u0002\b@H\u0096\u0001¢\u0006\u0004\bx\u0010yJ\u0010\u0010z\u001a\u00020\u0014H\u0096\u0001¢\u0006\u0004\bz\u0010\u001aJ\u0015\u0010|\u001a\u00070{¢\u0006\u0002\b@H\u0096\u0001¢\u0006\u0004\b|\u0010}J\u0016\u0010\u007f\u001a\u00070~¢\u0006\u0002\b@H\u0096\u0001¢\u0006\u0005\b\u007f\u0010\u0080\u0001J \u0010\u0081\u0001\u001a\u00020\u00142\u000b\u0010D\u001a\u00070~¢\u0006\u0002\b@H\u0096\u0001¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u0019\u0010\u0084\u0001\u001a\b0\u0083\u0001¢\u0006\u0002\b@H\u0096\u0001¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u0019\u0010\u0086\u0001\u001a\b0\u0083\u0001¢\u0006\u0002\b@H\u0096\u0001¢\u0006\u0006\b\u0086\u0001\u0010\u0085\u0001J!\u0010\u0087\u0001\u001a\u00020\u00142\f\u0010D\u001a\b0\u0083\u0001¢\u0006\u0002\b@H\u0096\u0001¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u001b\u0010\u008a\u0001\u001a\n\u0018\u00010\u0089\u0001¢\u0006\u0002\b@H\u0097\u0001¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0019\u0010\u008d\u0001\u001a\b0\u008c\u0001¢\u0006\u0002\b@H\u0096\u0001¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u0012\u0010\u008f\u0001\u001a\u00020(H\u0096\u0001¢\u0006\u0005\b\u008f\u0001\u0010QJ\u0012\u0010\u0090\u0001\u001a\u00020(H\u0097\u0001¢\u0006\u0005\b\u0090\u0001\u0010QJ\u0012\u0010\u0091\u0001\u001a\u00020(H\u0096\u0001¢\u0006\u0005\b\u0091\u0001\u0010QJ\u0012\u0010\u0092\u0001\u001a\u00020(H\u0097\u0001¢\u0006\u0005\b\u0092\u0001\u0010QJ\u0012\u0010\u0093\u0001\u001a\u00020(H\u0096\u0001¢\u0006\u0005\b\u0093\u0001\u0010QJ\u0012\u0010\u0094\u0001\u001a\u00020(H\u0097\u0001¢\u0006\u0005\b\u0094\u0001\u0010QJ\u0012\u0010\u0095\u0001\u001a\u00020(H\u0096\u0001¢\u0006\u0005\b\u0095\u0001\u0010QJ\u001a\u0010\u0096\u0001\u001a\t\u0018\u00010\u001b¢\u0006\u0002\b@H\u0096\u0001¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u0012\u0010\u0098\u0001\u001a\u00020(H\u0096\u0001¢\u0006\u0005\b\u0098\u0001\u0010QJ \u0010\u0099\u0001\u001a\u00070\u001b¢\u0006\u0002\b@2\u0006\u0010D\u001a\u00020(H\u0096\u0001¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u0012\u0010\u009b\u0001\u001a\u00020\u001fH\u0096\u0001¢\u0006\u0005\b\u009b\u0001\u0010gJ\u0012\u0010\u009c\u0001\u001a\u00020\u001fH\u0096\u0001¢\u0006\u0005\b\u009c\u0001\u0010gJ\u0012\u0010\u009d\u0001\u001a\u00020\u001fH\u0096\u0001¢\u0006\u0005\b\u009d\u0001\u0010gJ\u0012\u0010\u009e\u0001\u001a\u00020(H\u0096\u0001¢\u0006\u0005\b\u009e\u0001\u0010QJ\u0012\u0010\u009f\u0001\u001a\u00020\u001fH\u0096\u0001¢\u0006\u0005\b\u009f\u0001\u0010gJ\u0012\u0010 \u0001\u001a\u00020\u000eH\u0097\u0001¢\u0006\u0005\b \u0001\u0010KJ\u0012\u0010¡\u0001\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0005\b¡\u0001\u0010KJ\u0012\u0010¢\u0001\u001a\u00020\u000eH\u0097\u0001¢\u0006\u0005\b¢\u0001\u0010KJ\u0012\u0010£\u0001\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0005\b£\u0001\u0010KJ\u0012\u0010¤\u0001\u001a\u00020\u001fH\u0096\u0001¢\u0006\u0005\b¤\u0001\u0010gJ\u0012\u0010¥\u0001\u001a\u00020\u000eH\u0097\u0001¢\u0006\u0005\b¥\u0001\u0010KJ\u0012\u0010¦\u0001\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0005\b¦\u0001\u0010KJ\u0012\u0010§\u0001\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0005\b§\u0001\u0010KJ\u0012\u0010¨\u0001\u001a\u00020(H\u0096\u0001¢\u0006\u0005\b¨\u0001\u0010QJ\u0012\u0010©\u0001\u001a\u00020(H\u0096\u0001¢\u0006\u0005\b©\u0001\u0010QJ\u0012\u0010ª\u0001\u001a\u00020\u001fH\u0096\u0001¢\u0006\u0005\bª\u0001\u0010gJ\u0012\u0010«\u0001\u001a\u00020\u001fH\u0096\u0001¢\u0006\u0005\b«\u0001\u0010gJ\u0012\u0010¬\u0001\u001a\u00020\u001fH\u0096\u0001¢\u0006\u0005\b¬\u0001\u0010gJ\u0019\u0010®\u0001\u001a\b0\u00ad\u0001¢\u0006\u0002\b@H\u0096\u0001¢\u0006\u0006\b®\u0001\u0010¯\u0001J\u001a\u0010°\u0001\u001a\u00020\u00142\u0006\u0010D\u001a\u00020uH\u0096\u0001¢\u0006\u0005\b°\u0001\u0010wJ\u0013\u0010±\u0001\u001a\u00020uH\u0096\u0001¢\u0006\u0006\b±\u0001\u0010²\u0001J\u0012\u0010³\u0001\u001a\u00020\u0014H\u0096\u0001¢\u0006\u0005\b³\u0001\u0010\u001aJ#\u0010³\u0001\u001a\u00020\u00142\u000e\u0010D\u001a\n\u0018\u00010´\u0001¢\u0006\u0002\b@H\u0096\u0001¢\u0006\u0006\b³\u0001\u0010µ\u0001J#\u0010¶\u0001\u001a\u00020\u00142\u000e\u0010D\u001a\n\u0018\u00010´\u0001¢\u0006\u0002\b@H\u0096\u0001¢\u0006\u0006\b¶\u0001\u0010µ\u0001J#\u0010¸\u0001\u001a\u00020\u00142\u000e\u0010D\u001a\n\u0018\u00010·\u0001¢\u0006\u0002\b@H\u0096\u0001¢\u0006\u0006\b¸\u0001\u0010¹\u0001J#\u0010º\u0001\u001a\u00020\u00142\u000e\u0010D\u001a\n\u0018\u00010·\u0001¢\u0006\u0002\b@H\u0096\u0001¢\u0006\u0006\bº\u0001\u0010¹\u0001J#\u0010¼\u0001\u001a\u00020\u00142\u000e\u0010D\u001a\n\u0018\u00010»\u0001¢\u0006\u0002\b@H\u0096\u0001¢\u0006\u0006\b¼\u0001\u0010½\u0001J#\u0010¾\u0001\u001a\u00020\u00142\u000e\u0010D\u001a\n\u0018\u00010»\u0001¢\u0006\u0002\b@H\u0096\u0001¢\u0006\u0006\b¾\u0001\u0010½\u0001J#\u0010À\u0001\u001a\u00020\u00142\u000e\u0010D\u001a\n\u0018\u00010¿\u0001¢\u0006\u0002\b@H\u0096\u0001¢\u0006\u0006\bÀ\u0001\u0010Á\u0001J#\u0010Â\u0001\u001a\u00020\u00142\u000e\u0010D\u001a\n\u0018\u00010¿\u0001¢\u0006\u0002\b@H\u0096\u0001¢\u0006\u0006\bÂ\u0001\u0010Á\u0001J\u0019\u0010Ä\u0001\u001a\b0Ã\u0001¢\u0006\u0002\b@H\u0096\u0001¢\u0006\u0006\bÄ\u0001\u0010Å\u0001J\u0019\u0010Ç\u0001\u001a\b0Æ\u0001¢\u0006\u0002\b@H\u0097\u0001¢\u0006\u0006\bÇ\u0001\u0010È\u0001J\u0019\u0010Ê\u0001\u001a\b0É\u0001¢\u0006\u0002\b@H\u0096\u0001¢\u0006\u0006\bÊ\u0001\u0010Ë\u0001J\u0019\u0010Í\u0001\u001a\b0Ì\u0001¢\u0006\u0002\b@H\u0096\u0001¢\u0006\u0006\bÍ\u0001\u0010Î\u0001J\u0012\u0010Ï\u0001\u001a\u00020(H\u0096\u0001¢\u0006\u0005\bÏ\u0001\u0010QJ\u0012\u0010Ð\u0001\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0005\bÐ\u0001\u0010KJ\u001a\u0010Ñ\u0001\u001a\u00020\u00142\u0006\u0010D\u001a\u00020(H\u0097\u0001¢\u0006\u0005\bÑ\u0001\u00109J\"\u0010Ñ\u0001\u001a\u00020\u00142\u0006\u0010D\u001a\u00020(2\u0006\u0010d\u001a\u00020(H\u0096\u0001¢\u0006\u0005\bÑ\u0001\u00104J\u0012\u0010Ò\u0001\u001a\u00020\u0014H\u0097\u0001¢\u0006\u0005\bÒ\u0001\u0010\u001aJ\u001a\u0010Ò\u0001\u001a\u00020\u00142\u0006\u0010D\u001a\u00020(H\u0096\u0001¢\u0006\u0005\bÒ\u0001\u00109J\u0012\u0010Ó\u0001\u001a\u00020\u0014H\u0097\u0001¢\u0006\u0005\bÓ\u0001\u0010\u001aJ\u001a\u0010Ó\u0001\u001a\u00020\u00142\u0006\u0010D\u001a\u00020(H\u0096\u0001¢\u0006\u0005\bÓ\u0001\u00109J\u001a\u0010Ô\u0001\u001a\u00020\u00142\u0006\u0010D\u001a\u00020\u000eH\u0097\u0001¢\u0006\u0005\bÔ\u0001\u0010ZJ#\u0010Ô\u0001\u001a\u00020\u00142\u0006\u0010D\u001a\u00020\u000e2\u0006\u0010d\u001a\u00020(H\u0096\u0001¢\u0006\u0006\bÔ\u0001\u0010Õ\u0001J)\u0010Ö\u0001\u001a\u00020\u00142\f\u0010D\u001a\b0\u00ad\u0001¢\u0006\u0002\b@2\u0006\u0010d\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0006\bÖ\u0001\u0010×\u0001J\u001a\u0010Ø\u0001\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0006\bØ\u0001\u0010Ù\u0001R\u0017\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010Ú\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010Û\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010Ü\u0001R\u0017\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010Ý\u0001R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010Þ\u0001R\u001c\u0010à\u0001\u001a\u0005\u0018\u00010ß\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bà\u0001\u0010á\u0001R*\u0010ã\u0001\u001a\u00020\u00042\u0007\u0010â\u0001\u001a\u00020\u00048\u0006@BX\u0086.¢\u0006\u0010\n\u0006\bã\u0001\u0010ä\u0001\u001a\u0006\bå\u0001\u0010æ\u0001R*\u0010ç\u0001\u001a\u00020\n2\u0007\u0010â\u0001\u001a\u00020\n8\u0006@BX\u0086.¢\u0006\u0010\n\u0006\bç\u0001\u0010è\u0001\u001a\u0006\bé\u0001\u0010ê\u0001R\u0016\u0010ì\u0001\u001a\u00020\u000e8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bë\u0001\u0010K¨\u0006î\u0001"}, d2 = {"Lcom/deliveryhero/adtechsdk/presentation/AdPlayer;", "Lz2/M;", "Lcom/deliveryhero/adtechsdk/infrastructure/logging/AdtechSDKLogger;", SentryEvent.JsonKeys.LOGGER, "Lcom/deliveryhero/adtechsdk/DisplayAd;", "displayAd", "Landroidx/media3/exoplayer/ExoPlayer;", "exo", "Ldl/G;", "scope", "Lcom/deliveryhero/adtechsdk/presentation/StoryMediaSelector;", "storyMediaSelector", "Lcom/deliveryhero/adtechsdk/di/MediaSourceFactoryProvider;", "mediaSourceFactoryProvider", "", "autoPrepare", "<init>", "(Lcom/deliveryhero/adtechsdk/infrastructure/logging/AdtechSDKLogger;Lcom/deliveryhero/adtechsdk/DisplayAd;Landroidx/media3/exoplayer/ExoPlayer;Ldl/G;Lcom/deliveryhero/adtechsdk/presentation/StoryMediaSelector;Lcom/deliveryhero/adtechsdk/di/MediaSourceFactoryProvider;Z)V", "Landroidx/media3/ui/PlayerView;", "playerView", "", "bindToView", "(Landroidx/media3/ui/PlayerView;)V", "replaceDisplayAd", "(Lcom/deliveryhero/adtechsdk/DisplayAd;Lcom/deliveryhero/adtechsdk/presentation/StoryMediaSelector;)V", "release", "()V", "Lz2/y;", "mediaItem", "setMediaItem", "(Lz2/y;)V", "", "startPositionMs", "(Lz2/y;J)V", "", "mediaItems", "setMediaItems", "(Ljava/util/List;)V", "resetPosition", "(Ljava/util/List;Z)V", "", "startIndex", "(Ljava/util/List;IJ)V", "addMediaItem", "index", "(ILz2/y;)V", "(Lz2/y;Z)V", "addMediaItems", "(ILjava/util/List;)V", "fromIndex", "toIndex", "moveMediaItem", "(II)V", "newIndex", "moveMediaItems", "(III)V", "removeMediaItem", "(I)V", "removeMediaItems", "clearMediaItems", "replaceMediaItem", "replaceMediaItems", "(IILjava/util/List;)V", "Landroid/os/Looper;", "Lkotlin/jvm/internal/EnhancedNullability;", "getApplicationLooper", "()Landroid/os/Looper;", "Lz2/K;", "p0", "addListener", "(Lz2/K;)V", "removeListener", "isCommandAvailable", "(I)Z", "canAdvertiseSession", "()Z", "Lz2/I;", "getAvailableCommands", "()Lz2/I;", "prepare", "getPlaybackState", "()I", "getPlaybackSuppressionReason", "isPlaying", "Lz2/G;", "getPlayerError", "()Lz2/G;", "play", "pause", "setPlayWhenReady", "(Z)V", "getPlayWhenReady", "setRepeatMode", "getRepeatMode", "setShuffleModeEnabled", "getShuffleModeEnabled", "isLoading", "seekToDefaultPosition", "seekTo", "(J)V", "p1", "(IJ)V", "getSeekBackIncrement", "()J", "seekBack", "getSeekForwardIncrement", "seekForward", "hasPreviousMediaItem", "seekToPreviousMediaItem", "getMaxSeekToPreviousPosition", "seekToPrevious", "hasNextMediaItem", "seekToNextMediaItem", "seekToNext", "Lz2/H;", "setPlaybackParameters", "(Lz2/H;)V", "", "setPlaybackSpeed", "(F)V", "getPlaybackParameters", "()Lz2/H;", "stop", "Lz2/Y;", "getCurrentTracks", "()Lz2/Y;", "Lz2/W;", "getTrackSelectionParameters", "()Lz2/W;", "setTrackSelectionParameters", "(Lz2/W;)V", "Lz2/B;", "getMediaMetadata", "()Lz2/B;", "getPlaylistMetadata", "setPlaylistMetadata", "(Lz2/B;)V", "", "getCurrentManifest", "()Ljava/lang/Object;", "Lz2/Q;", "getCurrentTimeline", "()Lz2/Q;", "getCurrentPeriodIndex", "getCurrentWindowIndex", "getCurrentMediaItemIndex", "getNextWindowIndex", "getNextMediaItemIndex", "getPreviousWindowIndex", "getPreviousMediaItemIndex", "getCurrentMediaItem", "()Lz2/y;", "getMediaItemCount", "getMediaItemAt", "(I)Lz2/y;", "getDuration", "getCurrentPosition", "getBufferedPosition", "getBufferedPercentage", "getTotalBufferedDuration", "isCurrentWindowDynamic", "isCurrentMediaItemDynamic", "isCurrentWindowLive", "isCurrentMediaItemLive", "getCurrentLiveOffset", "isCurrentWindowSeekable", "isCurrentMediaItemSeekable", "isPlayingAd", "getCurrentAdGroupIndex", "getCurrentAdIndexInAdGroup", "getContentDuration", "getContentPosition", "getContentBufferedPosition", "Lz2/e;", "getAudioAttributes", "()Lz2/e;", "setVolume", "getVolume", "()F", "clearVideoSurface", "Landroid/view/Surface;", "(Landroid/view/Surface;)V", "setVideoSurface", "Landroid/view/SurfaceHolder;", "setVideoSurfaceHolder", "(Landroid/view/SurfaceHolder;)V", "clearVideoSurfaceHolder", "Landroid/view/SurfaceView;", "setVideoSurfaceView", "(Landroid/view/SurfaceView;)V", "clearVideoSurfaceView", "Landroid/view/TextureView;", "setVideoTextureView", "(Landroid/view/TextureView;)V", "clearVideoTextureView", "Lz2/c0;", "getVideoSize", "()Lz2/c0;", "LC2/A;", "getSurfaceSize", "()LC2/A;", "LB2/d;", "getCurrentCues", "()LB2/d;", "Lz2/j;", "getDeviceInfo", "()Lz2/j;", "getDeviceVolume", "isDeviceMuted", "setDeviceVolume", "increaseDeviceVolume", "decreaseDeviceVolume", "setDeviceMuted", "(ZI)V", "setAudioAttributes", "(Lz2/e;Z)V", "checkMediaCachedEnabled", "(Lcom/deliveryhero/adtechsdk/DisplayAd;)Z", "Lcom/deliveryhero/adtechsdk/infrastructure/logging/AdtechSDKLogger;", "Landroidx/media3/exoplayer/ExoPlayer;", "Ldl/G;", "Lcom/deliveryhero/adtechsdk/di/MediaSourceFactoryProvider;", "Z", "Lcom/deliveryhero/adtechsdk/presentation/AdPlayerTracker;", "playerTracker", "Lcom/deliveryhero/adtechsdk/presentation/AdPlayerTracker;", AppMeasurementSdk.ConditionalUserProperty.VALUE, "currentAd", "Lcom/deliveryhero/adtechsdk/DisplayAd;", "getCurrentAd", "()Lcom/deliveryhero/adtechsdk/DisplayAd;", "currentStoryMediaSelector", "Lcom/deliveryhero/adtechsdk/presentation/StoryMediaSelector;", "getCurrentStoryMediaSelector", "()Lcom/deliveryhero/adtechsdk/presentation/StoryMediaSelector;", "getShouldTrackVideo", "shouldTrackVideo", "Companion", "adtechsdk-video_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AdPlayer implements M {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean autoPrepare;
    private DisplayAd currentAd;
    private StoryMediaSelector currentStoryMediaSelector;
    private final ExoPlayer exo;
    private final AdtechSDKLogger logger;
    private final MediaSourceFactoryProvider mediaSourceFactoryProvider;
    private AdPlayerTracker playerTracker;
    private final G scope;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007¨\u0006\u000e"}, d2 = {"Lcom/deliveryhero/adtechsdk/presentation/AdPlayer$Companion;", "", "<init>", "()V", "create", "Lcom/deliveryhero/adtechsdk/presentation/AdPlayer;", "context", "Landroid/content/Context;", "displayAd", "Lcom/deliveryhero/adtechsdk/DisplayAd;", "storyMediaSelector", "Lcom/deliveryhero/adtechsdk/presentation/StoryMediaSelector;", "config", "Lcom/deliveryhero/adtechsdk/presentation/AdPlayerConfig;", "adtechsdk-video_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ AdPlayer create$default(Companion companion, Context context, DisplayAd displayAd, StoryMediaSelector storyMediaSelector, AdPlayerConfig adPlayerConfig, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                storyMediaSelector = StoryMediaSelector.PREVIEW;
            }
            if ((i10 & 8) != 0) {
                adPlayerConfig = new AdPlayerConfig(null, false, 3, null);
            }
            return companion.create(context, displayAd, storyMediaSelector, adPlayerConfig);
        }

        public final AdPlayer create(Context context, DisplayAd displayAd, StoryMediaSelector storyMediaSelector, AdPlayerConfig config) {
            Intrinsics.d(context, "context");
            Intrinsics.d(displayAd, "displayAd");
            Intrinsics.d(storyMediaSelector, "storyMediaSelector");
            Intrinsics.d(config, "config");
            I a2 = AdPlayerConfigKt.setLoadConfig(new C0497o(context.getApplicationContext()), config.getLoadConfig()).a();
            VideoServices videoServices = VideoServices.INSTANCE;
            AdtechSDKLogger logger = videoServices.isAttached() ? videoServices.getLogger() : null;
            C4061e c4061e = W.f42970a;
            return new AdPlayer(logger, displayAd, a2, J.b(o.f47249a.plus(J.d())), storyMediaSelector, videoServices.isAttached() ? videoServices.getMediaSourceFactoryProvider() : null, config.getAutoPrepare());
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StoryMediaSelector.values().length];
            try {
                iArr[StoryMediaSelector.PREVIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StoryMediaSelector.FULLSCREEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public AdPlayer(AdtechSDKLogger adtechSDKLogger, DisplayAd displayAd, ExoPlayer exo, G scope, StoryMediaSelector storyMediaSelector, MediaSourceFactoryProvider mediaSourceFactoryProvider, boolean z5) {
        Intrinsics.d(displayAd, "displayAd");
        Intrinsics.d(exo, "exo");
        Intrinsics.d(scope, "scope");
        Intrinsics.d(storyMediaSelector, "storyMediaSelector");
        this.logger = adtechSDKLogger;
        this.exo = exo;
        this.scope = scope;
        this.mediaSourceFactoryProvider = mediaSourceFactoryProvider;
        this.autoPrepare = z5;
        replaceDisplayAd(displayAd, storyMediaSelector);
    }

    private final boolean checkMediaCachedEnabled(DisplayAd displayAd) {
        Media media = displayAd.getCreative().getMedia();
        if (media instanceof VideoMedia) {
            Media media2 = displayAd.getCreative().getMedia();
            Intrinsics.b(media2, "null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.model.VideoMedia");
            return ((VideoMedia) media2).isCacheEnabled();
        }
        if (!(media instanceof StoryMedia)) {
            return false;
        }
        int i10 = WhenMappings.$EnumSwitchMapping$0[getCurrentStoryMediaSelector().ordinal()];
        if (i10 == 1) {
            Media media3 = displayAd.getCreative().getMedia();
            Intrinsics.b(media3, "null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.model.StoryMedia");
            return ((StoryMedia) media3).isPreviewCacheEnabled();
        }
        if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        Media media4 = displayAd.getCreative().getMedia();
        Intrinsics.b(media4, "null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.model.StoryMedia");
        return ((StoryMedia) media4).isFullscreenCacheEnabled();
    }

    public static final AdPlayer create(Context context, DisplayAd displayAd, StoryMediaSelector storyMediaSelector, AdPlayerConfig adPlayerConfig) {
        return INSTANCE.create(context, displayAd, storyMediaSelector, adPlayerConfig);
    }

    private final boolean getShouldTrackVideo() {
        return !(getCurrentAd().getCreative().getMedia() instanceof StoryMedia) || getCurrentStoryMediaSelector() == StoryMediaSelector.FULLSCREEN;
    }

    public void addListener(K p02) {
        Intrinsics.d(p02, "p0");
        ((I) this.exo).n.a(p02);
    }

    @kotlin.c
    public void addMediaItem(int index, C5398y mediaItem) {
        Intrinsics.d(mediaItem, "mediaItem");
    }

    @kotlin.c
    public void addMediaItems(int index, List<C5398y> mediaItems) {
        Intrinsics.d(mediaItems, "mediaItems");
    }

    public final void bindToView(PlayerView playerView) {
        Intrinsics.d(playerView, "playerView");
        throw null;
    }

    public boolean canAdvertiseSession() {
        this.exo.getClass();
        return true;
    }

    @kotlin.c
    public void clearMediaItems() {
    }

    public void clearVideoSurface() {
        ((I) this.exo).D();
    }

    public void clearVideoSurfaceHolder(SurfaceHolder p02) {
        I i10 = (I) this.exo;
        i10.m0();
        if (p02 == null || p02 != i10.f6978Z) {
            return;
        }
        i10.D();
    }

    public void clearVideoSurfaceView(SurfaceView p02) {
        I i10 = (I) this.exo;
        i10.m0();
        SurfaceHolder holder = p02 == null ? null : p02.getHolder();
        i10.m0();
        if (holder == null || holder != i10.f6978Z) {
            return;
        }
        i10.D();
    }

    public void clearVideoTextureView(TextureView p02) {
        I i10 = (I) this.exo;
        i10.m0();
        if (p02 == null || p02 != i10.c0) {
            return;
        }
        i10.D();
    }

    @kotlin.c
    public void decreaseDeviceVolume() {
        ((I) this.exo).m0();
    }

    public Looper getApplicationLooper() {
        Looper looper = ((I) this.exo).u;
        Intrinsics.c(looper, "getApplicationLooper(...)");
        return looper;
    }

    public C5379e getAudioAttributes() {
        I i10 = (I) this.exo;
        i10.m0();
        C5379e c5379e = i10.f6986f0;
        Intrinsics.c(c5379e, "getAudioAttributes(...)");
        return c5379e;
    }

    public /* bridge */ /* synthetic */ int getAudioSessionId() {
        return 0;
    }

    public z2.I getAvailableCommands() {
        I i10 = (I) this.exo;
        i10.m0();
        z2.I i11 = i10.f6972T;
        Intrinsics.c(i11, "getAvailableCommands(...)");
        return i11;
    }

    public int getBufferedPercentage() {
        y yVar = (y) this.exo;
        yVar.getClass();
        I i10 = (I) yVar;
        i10.m0();
        if (i10.f6972T.f58772a.f58900a.get(16)) {
            long F5 = i10.F();
            long K5 = i10.K();
            if (F5 != -9223372036854775807L && K5 != -9223372036854775807L) {
                if (K5 == 0) {
                    return 100;
                }
                long s02 = f.s0(F5, 100L);
                return P.j(androidx.room.I.G1((s02 == Long.MAX_VALUE || s02 == Long.MIN_VALUE) ? F5 / (K5 / 100) : s02 / K5), 0, 100);
            }
        }
        return 0;
    }

    public long getBufferedPosition() {
        return ((I) this.exo).F();
    }

    public long getContentBufferedPosition() {
        return ((I) this.exo).G();
    }

    public long getContentDuration() {
        return ((y) this.exo).h();
    }

    @Override // z2.M
    public long getContentPosition() {
        return ((I) this.exo).getContentPosition();
    }

    public final DisplayAd getCurrentAd() {
        DisplayAd displayAd = this.currentAd;
        if (displayAd != null) {
            return displayAd;
        }
        Intrinsics.k("currentAd");
        throw null;
    }

    @Override // z2.M
    public int getCurrentAdGroupIndex() {
        return ((I) this.exo).getCurrentAdGroupIndex();
    }

    @Override // z2.M
    public int getCurrentAdIndexInAdGroup() {
        return ((I) this.exo).getCurrentAdIndexInAdGroup();
    }

    public B2.d getCurrentCues() {
        I i10 = (I) this.exo;
        i10.m0();
        B2.d dVar = i10.f6992i0;
        Intrinsics.c(dVar, "getCurrentCues(...)");
        return dVar;
    }

    public long getCurrentLiveOffset() {
        y yVar = (y) this.exo;
        z2.P p10 = (z2.P) yVar.f50144b;
        I i10 = (I) yVar;
        Q currentTimeline = i10.getCurrentTimeline();
        if (currentTimeline.p() || currentTimeline.m(i10.getCurrentMediaItemIndex(), p10, 0L).f58797f == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (P.D(p10.f58798g) - p10.f58797f) - i10.getContentPosition();
    }

    public Object getCurrentManifest() {
        y yVar = (y) this.exo;
        yVar.getClass();
        I i10 = (I) yVar;
        Q currentTimeline = i10.getCurrentTimeline();
        if (currentTimeline.p()) {
            return null;
        }
        return currentTimeline.m(i10.getCurrentMediaItemIndex(), (z2.P) yVar.f50144b, 0L).f58795d;
    }

    public C5398y getCurrentMediaItem() {
        y yVar = (y) this.exo;
        yVar.getClass();
        I i10 = (I) yVar;
        Q currentTimeline = i10.getCurrentTimeline();
        if (currentTimeline.p()) {
            return null;
        }
        return currentTimeline.m(i10.getCurrentMediaItemIndex(), (z2.P) yVar.f50144b, 0L).f58794c;
    }

    @Override // z2.M
    public int getCurrentMediaItemIndex() {
        return ((I) this.exo).getCurrentMediaItemIndex();
    }

    @Override // z2.M
    public int getCurrentPeriodIndex() {
        return ((I) this.exo).getCurrentPeriodIndex();
    }

    @Override // z2.M
    public long getCurrentPosition() {
        return ((I) this.exo).getCurrentPosition();
    }

    public final StoryMediaSelector getCurrentStoryMediaSelector() {
        StoryMediaSelector storyMediaSelector = this.currentStoryMediaSelector;
        if (storyMediaSelector != null) {
            return storyMediaSelector;
        }
        Intrinsics.k("currentStoryMediaSelector");
        throw null;
    }

    @Override // z2.M
    public Q getCurrentTimeline() {
        Q currentTimeline = ((I) this.exo).getCurrentTimeline();
        Intrinsics.c(currentTimeline, "getCurrentTimeline(...)");
        return currentTimeline;
    }

    @Override // z2.M
    public Y getCurrentTracks() {
        Y currentTracks = ((I) this.exo).getCurrentTracks();
        Intrinsics.c(currentTracks, "getCurrentTracks(...)");
        return currentTracks;
    }

    @kotlin.c
    public int getCurrentWindowIndex() {
        y yVar = (y) this.exo;
        yVar.getClass();
        return ((I) yVar).getCurrentMediaItemIndex();
    }

    public C5384j getDeviceInfo() {
        I i10 = (I) this.exo;
        i10.m0();
        C5384j c5384j = i10.f7000n0;
        Intrinsics.c(c5384j, "getDeviceInfo(...)");
        return c5384j;
    }

    public int getDeviceVolume() {
        ((I) this.exo).m0();
        return 0;
    }

    public long getDuration() {
        return ((I) this.exo).K();
    }

    public long getMaxSeekToPreviousPosition() {
        I i10 = (I) this.exo;
        i10.m0();
        return i10.f7008r0;
    }

    public C5398y getMediaItemAt(int p02) {
        y yVar = (y) this.exo;
        yVar.getClass();
        C5398y c5398y = ((I) yVar).getCurrentTimeline().m(p02, (z2.P) yVar.f50144b, 0L).f58794c;
        Intrinsics.c(c5398y, "getMediaItemAt(...)");
        return c5398y;
    }

    public int getMediaItemCount() {
        y yVar = (y) this.exo;
        yVar.getClass();
        return ((I) yVar).getCurrentTimeline().o();
    }

    public C5373B getMediaMetadata() {
        I i10 = (I) this.exo;
        i10.m0();
        C5373B c5373b = i10.f6973U;
        Intrinsics.c(c5373b, "getMediaMetadata(...)");
        return c5373b;
    }

    public int getNextMediaItemIndex() {
        return ((y) this.exo).k();
    }

    @kotlin.c
    public int getNextWindowIndex() {
        return ((y) this.exo).k();
    }

    @Override // z2.M
    public boolean getPlayWhenReady() {
        return ((I) this.exo).getPlayWhenReady();
    }

    public H getPlaybackParameters() {
        H L10 = ((I) this.exo).L();
        Intrinsics.c(L10, "getPlaybackParameters(...)");
        return L10;
    }

    @Override // z2.M
    public int getPlaybackState() {
        return ((I) this.exo).getPlaybackState();
    }

    @Override // z2.M
    public int getPlaybackSuppressionReason() {
        return ((I) this.exo).getPlaybackSuppressionReason();
    }

    @Override // z2.M
    public z2.G getPlayerError() {
        I i10 = (I) this.exo;
        i10.m0();
        return i10.f7012t0.f7286f;
    }

    public C5373B getPlaylistMetadata() {
        I i10 = (I) this.exo;
        i10.m0();
        C5373B c5373b = i10.f6974V;
        Intrinsics.c(c5373b, "getPlaylistMetadata(...)");
        return c5373b;
    }

    public int getPreviousMediaItemIndex() {
        return ((y) this.exo).l();
    }

    @kotlin.c
    public int getPreviousWindowIndex() {
        return ((y) this.exo).l();
    }

    public int getRepeatMode() {
        I i10 = (I) this.exo;
        i10.m0();
        return i10.f6961I;
    }

    public long getSeekBackIncrement() {
        I i10 = (I) this.exo;
        i10.m0();
        return i10.f7004p0;
    }

    public long getSeekForwardIncrement() {
        I i10 = (I) this.exo;
        i10.m0();
        return i10.f7006q0;
    }

    public boolean getShuffleModeEnabled() {
        I i10 = (I) this.exo;
        i10.m0();
        return i10.f6962J;
    }

    public A getSurfaceSize() {
        I i10 = (I) this.exo;
        i10.m0();
        A a2 = i10.f6984e0;
        Intrinsics.c(a2, "getSurfaceSize(...)");
        return a2;
    }

    @Override // z2.M
    public long getTotalBufferedDuration() {
        return ((I) this.exo).getTotalBufferedDuration();
    }

    public z2.W getTrackSelectionParameters() {
        z2.W N4 = ((I) this.exo).N();
        Intrinsics.c(N4, "getTrackSelectionParameters(...)");
        return N4;
    }

    public c0 getVideoSize() {
        I i10 = (I) this.exo;
        i10.m0();
        c0 c0Var = i10.f7002o0;
        Intrinsics.c(c0Var, "getVideoSize(...)");
        return c0Var;
    }

    public float getVolume() {
        I i10 = (I) this.exo;
        i10.m0();
        return i10.f6988g0;
    }

    public boolean hasNextMediaItem() {
        return ((y) this.exo).m();
    }

    public boolean hasPreviousMediaItem() {
        return ((y) this.exo).n();
    }

    @kotlin.c
    public void increaseDeviceVolume() {
        ((I) this.exo).m0();
    }

    public boolean isCommandAvailable(int p02) {
        y yVar = (y) this.exo;
        yVar.getClass();
        I i10 = (I) yVar;
        i10.m0();
        return i10.f6972T.f58772a.f58900a.get(p02);
    }

    public boolean isCurrentMediaItemDynamic() {
        return ((y) this.exo).p();
    }

    public boolean isCurrentMediaItemLive() {
        return ((y) this.exo).q();
    }

    public boolean isCurrentMediaItemSeekable() {
        return ((y) this.exo).r();
    }

    @kotlin.c
    public boolean isCurrentWindowDynamic() {
        return ((y) this.exo).p();
    }

    @kotlin.c
    public boolean isCurrentWindowLive() {
        return ((y) this.exo).q();
    }

    @kotlin.c
    public boolean isCurrentWindowSeekable() {
        return ((y) this.exo).r();
    }

    public boolean isDeviceMuted() {
        ((I) this.exo).m0();
        return false;
    }

    public boolean isLoading() {
        I i10 = (I) this.exo;
        i10.m0();
        return i10.f7012t0.f7287g;
    }

    public boolean isPlaying() {
        return ((y) this.exo).s();
    }

    @Override // z2.M
    public boolean isPlayingAd() {
        return ((I) this.exo).isPlayingAd();
    }

    @kotlin.c
    public void moveMediaItem(int fromIndex, int toIndex) {
    }

    @kotlin.c
    public void moveMediaItems(int fromIndex, int toIndex, int newIndex) {
    }

    public abstract /* synthetic */ void mute();

    public void pause() {
        y yVar = (y) this.exo;
        yVar.getClass();
        I i10 = (I) yVar;
        i10.m0();
        i10.j0(1, false);
    }

    public void play() {
        y yVar = (y) this.exo;
        yVar.getClass();
        I i10 = (I) yVar;
        i10.m0();
        i10.j0(1, true);
    }

    public void prepare() {
        ((I) this.exo).S();
    }

    public void release() {
        AdPlayerTracker adPlayerTracker = this.playerTracker;
        if (adPlayerTracker != null) {
            adPlayerTracker.release();
        }
        this.playerTracker = null;
        J.g(this.scope.getCoroutineContext(), null);
        ((I) this.exo).T();
    }

    public void removeListener(K p02) {
        Intrinsics.d(p02, "p0");
        ((I) this.exo).U(p02);
    }

    @kotlin.c
    public void removeMediaItem(int index) {
    }

    @kotlin.c
    public void removeMediaItems(int fromIndex, int toIndex) {
    }

    public final void replaceDisplayAd(DisplayAd displayAd, StoryMediaSelector storyMediaSelector) {
        int i10;
        int i11;
        int i12;
        Pair Q7;
        Intrinsics.d(displayAd, "displayAd");
        Intrinsics.d(storyMediaSelector, "storyMediaSelector");
        this.currentAd = displayAd;
        this.currentStoryMediaSelector = storyMediaSelector;
        AdPlayerTracker adPlayerTracker = this.playerTracker;
        if (adPlayerTracker != null) {
            adPlayerTracker.release();
        }
        this.playerTracker = null;
        if (getShouldTrackVideo()) {
            this.playerTracker = new AdPlayerTracker(getCurrentAd().getAdTracker(), this.scope, this.exo);
        }
        kotlin.Pair<C5398y, Size> mediaItemWithResolution = AdPlayerKt.toMediaItemWithResolution(displayAd, storyMediaSelector, this.logger);
        C5398y c5398y = (C5398y) mediaItemWithResolution.f50799a;
        Size size = (Size) mediaItemWithResolution.f50800b;
        I i13 = (I) this.exo;
        C3269j c3269j = (C3269j) i13.N();
        c3269j.getClass();
        C3268i c3268i = new C3268i(c3269j);
        int width = size.getWidth();
        int height = size.getHeight();
        c3268i.f58815a = width;
        c3268i.f58816b = height;
        i13.b0(new C3269j(c3268i));
        if (c5398y != null) {
            boolean checkMediaCachedEnabled = checkMediaCachedEnabled(displayAd);
            MediaSourceFactoryProvider mediaSourceFactoryProvider = this.mediaSourceFactoryProvider;
            InterfaceC1549B factory = mediaSourceFactoryProvider != null ? mediaSourceFactoryProvider.getFactory(checkMediaCachedEnabled) : null;
            if (factory != null) {
                AbstractC1557a c2 = factory.c(c5398y);
                Intrinsics.c(c2, "createMediaSource(...)");
                I i14 = (I) this.exo;
                i14.m0();
                List singletonList = Collections.singletonList(c2);
                i14.m0();
                i14.Y(singletonList);
            } else {
                ((y) this.exo).z(c5398y);
            }
            if (this.autoPrepare) {
                ((I) this.exo).S();
                return;
            }
            return;
        }
        I i15 = (I) this.exo;
        i15.m0();
        i15.h0(null);
        l0 l0Var = l0.f46302e;
        long j10 = i15.f7012t0.f7297s;
        i15.f6992i0 = new B2.d(l0Var);
        y yVar = (y) this.exo;
        yVar.getClass();
        I i16 = (I) yVar;
        ArrayList arrayList = i16.f7005q;
        i16.m0();
        int size2 = arrayList.size();
        int min = Math.min(Integer.MAX_VALUE, size2);
        if (size2 <= 0 || min == 0) {
            return;
        }
        m0 m0Var = i16.f7012t0;
        int J10 = i16.J(m0Var);
        long H4 = i16.H(m0Var);
        Q q5 = m0Var.f7281a;
        i16.f6963K++;
        for (int i17 = min - 1; i17 >= 0; i17--) {
            arrayList.remove(i17);
        }
        h0 h0Var = i16.f6970R;
        int[] iArr = h0Var.f23453b;
        int[] iArr2 = new int[iArr.length - min];
        int i18 = 0;
        for (int i19 = 0; i19 < iArr.length; i19++) {
            int i20 = iArr[i19];
            if (i20 < 0 || i20 >= min) {
                int i21 = i19 - i18;
                if (i20 >= 0) {
                    i20 -= min;
                }
                iArr2[i21] = i20;
            } else {
                i18++;
            }
        }
        i16.f6970R = new h0(iArr2, new Random(h0Var.f23452a.nextLong()));
        r0 r0Var = new r0(i16.f7005q, i16.f6970R);
        if (q5.p() || r0Var.p()) {
            i10 = J10;
            i11 = -1;
            i12 = 1;
            boolean z5 = !q5.p() && r0Var.p();
            int i22 = z5 ? -1 : i10;
            if (z5) {
                H4 = -9223372036854775807L;
            }
            Q7 = i16.Q(r0Var, i22, H4);
        } else {
            Pair i23 = q5.i((z2.P) i16.f50144b, i16.f7003p, J10, P.Q(H4));
            Object obj = i23.first;
            if (r0Var.b(obj) != -1) {
                Q7 = i23;
                i10 = J10;
                i11 = -1;
                i12 = 1;
            } else {
                i10 = J10;
                i12 = 1;
                int U10 = I2.Q.U((z2.P) i16.f50144b, i16.f7003p, i16.f6961I, i16.f6962J, obj, q5, r0Var);
                if (U10 != -1) {
                    z2.P p10 = (z2.P) i16.f50144b;
                    r0Var.m(U10, p10, 0L);
                    Q7 = i16.Q(r0Var, U10, P.e0(p10.f58803l));
                } else {
                    Q7 = i16.Q(r0Var, -1, -9223372036854775807L);
                }
                i11 = -1;
            }
        }
        m0 P5 = i16.P(m0Var, r0Var, Q7);
        int i24 = P5.f7285e;
        if (i24 != i12 && i24 != 4 && i10 >= 0 && i10 < min) {
            if (I2.Q.U((z2.P) i16.f50144b, i16.f7003p, i16.f6961I, i16.f6962J, m0Var.f7282b.f23255a, q5, r0Var) == i11) {
                P5 = I.O(P5, 4);
            }
        }
        m0 m0Var2 = P5;
        I2.Q q10 = i16.m;
        h0 h0Var2 = i16.f6970R;
        C2.K k10 = q10.f7084h;
        k10.getClass();
        C2.J b7 = C2.K.b();
        b7.f2279a = k10.f2281a.obtainMessage(20, 0, min, h0Var2);
        b7.b();
        i16.k0(m0Var2, 0, !m0Var2.f7282b.f23255a.equals(i16.f7012t0.f7282b.f23255a), 4, i16.I(m0Var2), -1, false);
    }

    @kotlin.c
    public void replaceMediaItem(int index, C5398y mediaItem) {
        Intrinsics.d(mediaItem, "mediaItem");
    }

    @kotlin.c
    public void replaceMediaItems(int fromIndex, int toIndex, List<C5398y> mediaItems) {
        Intrinsics.d(mediaItems, "mediaItems");
    }

    public void seekBack() {
        y yVar = (y) this.exo;
        yVar.getClass();
        I i10 = (I) yVar;
        i10.m0();
        yVar.x(11, -i10.f7004p0);
    }

    public void seekForward() {
        y yVar = (y) this.exo;
        yVar.getClass();
        I i10 = (I) yVar;
        i10.m0();
        yVar.x(12, i10.f7006q0);
    }

    public void seekTo(long p02) {
        ((y) this.exo).w(5, p02);
    }

    public void seekToDefaultPosition() {
        y yVar = (y) this.exo;
        yVar.getClass();
        yVar.v(((I) yVar).getCurrentMediaItemIndex(), -9223372036854775807L, false);
    }

    public void seekToNext() {
        y yVar = (y) this.exo;
        yVar.getClass();
        I i10 = (I) yVar;
        if (i10.getCurrentTimeline().p() || i10.isPlayingAd()) {
            yVar.o();
            return;
        }
        if (!yVar.m()) {
            if (yVar.q() && yVar.p()) {
                yVar.v(i10.getCurrentMediaItemIndex(), -9223372036854775807L, false);
                return;
            } else {
                yVar.o();
                return;
            }
        }
        int k10 = yVar.k();
        if (k10 == -1) {
            yVar.o();
        } else if (k10 == i10.getCurrentMediaItemIndex()) {
            yVar.v(i10.getCurrentMediaItemIndex(), -9223372036854775807L, true);
        } else {
            yVar.v(k10, -9223372036854775807L, false);
        }
    }

    public void seekToNextMediaItem() {
        y yVar = (y) this.exo;
        int k10 = yVar.k();
        if (k10 == -1) {
            yVar.o();
            return;
        }
        I i10 = (I) yVar;
        if (k10 == i10.getCurrentMediaItemIndex()) {
            yVar.v(i10.getCurrentMediaItemIndex(), -9223372036854775807L, true);
        } else {
            yVar.v(k10, -9223372036854775807L, false);
        }
    }

    public void seekToPrevious() {
        y yVar = (y) this.exo;
        yVar.getClass();
        I i10 = (I) yVar;
        if (i10.getCurrentTimeline().p() || i10.isPlayingAd()) {
            yVar.o();
            return;
        }
        boolean n = yVar.n();
        if (yVar.q() && !yVar.r()) {
            if (n) {
                yVar.y(7);
                return;
            } else {
                yVar.o();
                return;
            }
        }
        if (n) {
            long currentPosition = i10.getCurrentPosition();
            i10.m0();
            if (currentPosition <= i10.f7008r0) {
                yVar.y(7);
                return;
            }
        }
        yVar.w(7, 0L);
    }

    public void seekToPreviousMediaItem() {
        ((y) this.exo).y(6);
    }

    public void setAudioAttributes(C5379e p02, boolean p1) {
        Intrinsics.d(p02, "p0");
        ((I) this.exo).X(p02, p1);
    }

    @kotlin.c
    public void setDeviceMuted(boolean p02) {
        ((I) this.exo).m0();
    }

    @kotlin.c
    public void setDeviceVolume(int p02) {
        ((I) this.exo).m0();
    }

    @kotlin.c
    public void setMediaItem(C5398y mediaItem) {
        Intrinsics.d(mediaItem, "mediaItem");
    }

    @kotlin.c
    public void setMediaItems(List<C5398y> mediaItems) {
        Intrinsics.d(mediaItems, "mediaItems");
    }

    public void setPlayWhenReady(boolean p02) {
        I i10 = (I) this.exo;
        i10.m0();
        i10.j0(1, p02);
    }

    public void setPlaybackParameters(H p02) {
        Intrinsics.d(p02, "p0");
        ((I) this.exo).Z(p02);
    }

    public void setPlaybackSpeed(float p02) {
        y yVar = (y) this.exo;
        yVar.getClass();
        I i10 = (I) yVar;
        i10.Z(new H(p02, i10.L().f58770b));
    }

    public void setPlaylistMetadata(C5373B p02) {
        Intrinsics.d(p02, "p0");
        I i10 = (I) this.exo;
        i10.m0();
        if (p02.equals(i10.f6974V)) {
            return;
        }
        i10.f6974V = p02;
        i10.n.e(15, new Ch.d(7, i10));
    }

    public void setRepeatMode(int p02) {
        ((I) this.exo).a0(p02);
    }

    public void setShuffleModeEnabled(boolean p02) {
        I i10 = (I) this.exo;
        C0223p c0223p = i10.n;
        i10.m0();
        if (i10.f6962J != p02) {
            i10.f6962J = p02;
            C2.K k10 = i10.m.f7084h;
            k10.getClass();
            C2.J b7 = C2.K.b();
            b7.f2279a = k10.f2281a.obtainMessage(12, p02 ? 1 : 0, 0);
            b7.b();
            c0223p.c(9, new C0503v(p02, 0));
            i10.i0();
            c0223p.b();
        }
    }

    public void setTrackSelectionParameters(z2.W p02) {
        Intrinsics.d(p02, "p0");
        ((I) this.exo).b0(p02);
    }

    public void setVideoSurface(Surface p02) {
        ((I) this.exo).d0(p02);
    }

    public void setVideoSurfaceHolder(SurfaceHolder p02) {
        ((I) this.exo).e0(p02);
    }

    public void setVideoSurfaceView(SurfaceView p02) {
        ((I) this.exo).f0(p02);
    }

    public void setVideoTextureView(TextureView p02) {
        I i10 = (I) this.exo;
        i10.m0();
        if (p02 == null) {
            i10.D();
            return;
        }
        i10.V();
        i10.c0 = p02;
        if (p02.getSurfaceTextureListener() != null) {
            AbstractC0209b.g("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
        }
        p02.setSurfaceTextureListener(i10.f7017x);
        SurfaceTexture surfaceTexture = p02.isAvailable() ? p02.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            i10.c0(null);
            i10.R(0, 0);
        } else {
            Surface surface = new Surface(surfaceTexture);
            i10.c0(surface);
            i10.f6977Y = surface;
            i10.R(p02.getWidth(), p02.getHeight());
        }
    }

    public void setVolume(float p02) {
        ((I) this.exo).g0(p02);
    }

    public void stop() {
        I i10 = (I) this.exo;
        i10.m0();
        i10.h0(null);
        l0 l0Var = l0.f46302e;
        long j10 = i10.f7012t0.f7297s;
        i10.f6992i0 = new B2.d(l0Var);
    }

    public abstract /* synthetic */ void unmute();

    @kotlin.c
    public void addMediaItem(C5398y mediaItem) {
        Intrinsics.d(mediaItem, "mediaItem");
    }

    @kotlin.c
    public void addMediaItems(List<C5398y> mediaItems) {
        Intrinsics.d(mediaItems, "mediaItems");
    }

    public void clearVideoSurface(Surface p02) {
        I i10 = (I) this.exo;
        i10.m0();
        if (p02 == null || p02 != i10.f6976X) {
            return;
        }
        i10.D();
    }

    public void decreaseDeviceVolume(int p02) {
        ((I) this.exo).m0();
    }

    public void increaseDeviceVolume(int p02) {
        ((I) this.exo).m0();
    }

    public void seekTo(int p02, long p1) {
        ((y) this.exo).v(p02, p1, false);
    }

    public void setDeviceMuted(boolean p02, int p1) {
        ((I) this.exo).m0();
    }

    public void setDeviceVolume(int p02, int p1) {
        ((I) this.exo).m0();
    }

    @kotlin.c
    public void setMediaItem(C5398y mediaItem, long startPositionMs) {
        Intrinsics.d(mediaItem, "mediaItem");
    }

    @kotlin.c
    public void setMediaItems(List<C5398y> mediaItems, int startIndex, long startPositionMs) {
        Intrinsics.d(mediaItems, "mediaItems");
    }

    public void seekToDefaultPosition(int p02) {
        ((y) this.exo).v(p02, -9223372036854775807L, false);
    }

    @kotlin.c
    public void setMediaItem(C5398y mediaItem, boolean resetPosition) {
        Intrinsics.d(mediaItem, "mediaItem");
    }

    @kotlin.c
    public void setMediaItems(List<C5398y> mediaItems, boolean resetPosition) {
        Intrinsics.d(mediaItems, "mediaItems");
    }
}
