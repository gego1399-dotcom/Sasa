package com.shakebugs.shake.internal.domain.models;

import A.AbstractC0032a;
import A.B;
import Ne.a;
import Ne.c;
import Rh.C;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.huawei.hms.push.AttributionReporter;
import com.shakebugs.shake.internal.domain.models.crash.CrashThread;
import com.shakebugs.shake.report.ReportType;
import com.shakebugs.shake.report.ShakeFile;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryEvent;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;

@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b6\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\bk\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001Bý\u0003\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001d\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001f\u0012\b\b\u0002\u0010 \u001a\u00020\u001f\u0012\b\b\u0002\u0010!\u001a\u00020\u001d\u0012\b\b\u0002\u0010\"\u001a\u00020\u001d\u0012\b\b\u0002\u0010#\u001a\u00020\u0016\u0012\b\b\u0002\u0010$\u001a\u00020\u0016\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010'\u001a\u00020\u0003\u0012\b\b\u0002\u0010(\u001a\u00020\u0003\u0012\b\b\u0002\u0010)\u001a\u00020\u0016\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010.\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u000100\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0003\u0012\u0018\b\u0002\u00102\u001a\u0012\u0012\u0004\u0012\u00020\u000303j\b\u0012\u0004\u0012\u00020\u0003`4\u0012\u0010\b\u0002\u00105\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010\b\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u00108\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010\b\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010;J\f\u0010±\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010²\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010³\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010´\u0001\u001a\u00020\u0003HÆ\u0003J\u0018\u0010µ\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0014HÆ\u0003J\n\u0010¶\u0001\u001a\u00020\u0016HÆ\u0003J\n\u0010·\u0001\u001a\u00020\u0018HÆ\u0003J\n\u0010¸\u0001\u001a\u00020\u0016HÆ\u0003J\n\u0010¹\u0001\u001a\u00020\u0018HÆ\u0003J\n\u0010º\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010»\u0001\u001a\u00020\u001dHÆ\u0003J\n\u0010¼\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010½\u0001\u001a\u00020\u001fHÆ\u0003J\n\u0010¾\u0001\u001a\u00020\u001fHÆ\u0003J\n\u0010¿\u0001\u001a\u00020\u001dHÆ\u0003J\n\u0010À\u0001\u001a\u00020\u001dHÆ\u0003J\n\u0010Á\u0001\u001a\u00020\u0016HÆ\u0003J\n\u0010Â\u0001\u001a\u00020\u0016HÆ\u0003J\f\u0010Ã\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010Ä\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010Å\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Æ\u0001\u001a\u00020\u0003HÆ\u0003J\f\u0010Ç\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010È\u0001\u001a\u00020\u0016HÆ\u0003J\f\u0010É\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010Ê\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010Ë\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010Ì\u0001\u001a\u0004\u0018\u00010.HÆ\u0003J\f\u0010Í\u0001\u001a\u0004\u0018\u000100HÆ\u0003J\f\u0010Î\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001a\u0010Ï\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u000303j\b\u0012\u0004\u0012\u00020\u0003`4HÆ\u0003J\u0012\u0010Ð\u0001\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010\bHÆ\u0003J\f\u0010Ñ\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010Ò\u0001\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u0012\u0010Ó\u0001\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010\bHÆ\u0003J\f\u0010Ô\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010Õ\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\bHÆ\u0003J\f\u0010Ö\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010×\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010Ø\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010Ù\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0082\u0004\u0010Ú\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u00052\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010!\u001a\u00020\u001d2\b\b\u0002\u0010\"\u001a\u00020\u001d2\b\b\u0002\u0010#\u001a\u00020\u00162\b\b\u0002\u0010$\u001a\u00020\u00162\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010'\u001a\u00020\u00032\b\b\u0002\u0010(\u001a\u00020\u00032\b\b\u0002\u0010)\u001a\u00020\u00162\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010-\u001a\u0004\u0018\u00010.2\n\b\u0002\u0010/\u001a\u0004\u0018\u0001002\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00032\u0018\b\u0002\u00102\u001a\u0012\u0012\u0004\u0012\u00020\u000303j\b\u0012\u0004\u0012\u00020\u0003`42\u0010\b\u0002\u00105\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010\b2\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u00108\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010\b2\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0016\u0010Û\u0001\u001a\u00020\u00052\n\u0010Ü\u0001\u001a\u0005\u0018\u00010Ý\u0001HÖ\u0003J\u0007\u0010Þ\u0001\u001a\u00020\u0003J\n\u0010ß\u0001\u001a\u00020\u0016HÖ\u0001J\u0007\u0010à\u0001\u001a\u00020\u0005J\n\u0010á\u0001\u001a\u00020\u0003HÖ\u0001R \u0010/\u001a\u0004\u0018\u0001008\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R \u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001e\u0010)\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u001e\u0010!\u001a\u00020\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001e\u0010\u001c\u001a\u00020\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010I\"\u0004\bM\u0010KR\u001e\u0010\u0017\u001a\u00020\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u001e\u0010\u0015\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010E\"\u0004\bS\u0010GR \u0010-\u001a\u0004\u0018\u00010.8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR \u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010A\"\u0004\bY\u0010CR \u0010:\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010A\"\u0004\b[\u0010CR \u00107\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010A\"\u0004\b]\u0010CR\u001e\u0010\u0012\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b^\u0010A\"\u0004\b_\u0010CR&\u00108\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\u001e\u0010$\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010E\"\u0004\be\u0010GR \u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u0010A\"\u0004\bg\u0010CR\u001e\u0010\u001a\u001a\u00020\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010O\"\u0004\bi\u0010QR\u001e\u0010\u001b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010j\"\u0004\bk\u0010lR \u0010+\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bm\u0010A\"\u0004\bn\u0010CR \u0010o\u001a\b\u0012\u0004\u0012\u00020q0pX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u0010a\"\u0004\bs\u0010cR\u001c\u0010t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bu\u0010A\"\u0004\bv\u0010CR\u001c\u0010w\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bx\u0010A\"\u0004\by\u0010CR \u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bz\u0010A\"\u0004\b{\u0010CR,\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR \u0010'\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0080\u0001\u0010A\"\u0005\b\u0081\u0001\u0010CR \u0010(\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0082\u0001\u0010A\"\u0005\b\u0083\u0001\u0010CR \u0010\u0019\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0084\u0001\u0010E\"\u0005\b\u0085\u0001\u0010GR \u0010#\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0086\u0001\u0010E\"\u0005\b\u0087\u0001\u0010GR\"\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0088\u0001\u0010A\"\u0005\b\u0089\u0001\u0010CR&\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008a\u0001\u0010a\"\u0005\b\u008b\u0001\u0010cR&\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008c\u0001\u0010a\"\u0005\b\u008d\u0001\u0010cR\"\u0010*\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008e\u0001\u0010A\"\u0005\b\u008f\u0001\u0010CR\"\u00101\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0090\u0001\u0010A\"\u0005\b\u0091\u0001\u0010CR\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0092\u0001\u0010A\"\u0005\b\u0093\u0001\u0010CR\"\u0010&\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0094\u0001\u0010A\"\u0005\b\u0095\u0001\u0010CR\"\u0010%\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0096\u0001\u0010A\"\u0005\b\u0097\u0001\u0010CR\"\u0010,\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0098\u0001\u0010A\"\u0005\b\u0099\u0001\u0010CR\u001f\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009b\u0001\u0010A\"\u0005\b\u009c\u0001\u0010CR2\u00102\u001a\u0012\u0012\u0004\u0012\u00020\u000303j\b\u0012\u0004\u0012\u00020\u0003`48\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001\"\u0006\b\u009f\u0001\u0010 \u0001R(\u00105\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¡\u0001\u0010a\"\u0005\b¢\u0001\u0010cR\"\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b£\u0001\u0010A\"\u0005\b¤\u0001\u0010CR\"\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0006\b§\u0001\u0010¨\u0001R \u0010\"\u001a\u00020\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b©\u0001\u0010I\"\u0005\bª\u0001\u0010KR\"\u0010\u001e\u001a\u00020\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b«\u0001\u0010¦\u0001\"\u0006\b¬\u0001\u0010¨\u0001R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u00ad\u0001\u0010A\"\u0005\b®\u0001\u0010CR \u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¯\u0001\u0010j\"\u0005\b°\u0001\u0010l¨\u0006â\u0001"}, d2 = {"Lcom/shakebugs/shake/internal/domain/models/ShakeReport;", "Ljava/io/Serializable;", "reportType", "", "userReported", "", "userId", "remoteFiles", "", "Lcom/shakebugs/shake/internal/domain/models/RemoteShakeFile;", "permissions", "Lcom/shakebugs/shake/internal/domain/models/Permission;", "device", "osVersion", "timezone", "locale", AttributionReporter.APP_VERSION, "buildVersion", "currentView", "metadata", "", "batteryStatus", "", "batteryLevel", "", "nfcStatus", "fontScale", "isLowPowerModeEnabled", "availableMemory", "", "usedMemory", "", "usedAppMemory", "availableDiskSpace", "usedDiskSpace", "orientation", "density", "screenWidth", "screenHeight", "networkName", "networkType", "authentication", "remoteScreenshot", "issueReportedTime", "shakeAppVersion", "blackBox", "Lcom/shakebugs/shake/internal/domain/models/BlackBox;", "activityHistory", "Lcom/shakebugs/shake/internal/domain/models/ActivityHistory;", "remoteVideo", SentryBaseEvent.JsonKeys.TAGS, "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", SentryEvent.JsonKeys.THREADS, "Lcom/shakebugs/shake/internal/domain/models/crash/CrashThread;", "clusterId", "customFields", "Lcom/shakebugs/shake/internal/domain/models/CustomField;", "chatMessage", "(Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;IFIFZJDDJJIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/shakebugs/shake/internal/domain/models/BlackBox;Lcom/shakebugs/shake/internal/domain/models/ActivityHistory;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getActivityHistory", "()Lcom/shakebugs/shake/internal/domain/models/ActivityHistory;", "setActivityHistory", "(Lcom/shakebugs/shake/internal/domain/models/ActivityHistory;)V", "getAppVersion", "()Ljava/lang/String;", "setAppVersion", "(Ljava/lang/String;)V", "getAuthentication", "()I", "setAuthentication", "(I)V", "getAvailableDiskSpace", "()J", "setAvailableDiskSpace", "(J)V", "getAvailableMemory", "setAvailableMemory", "getBatteryLevel", "()F", "setBatteryLevel", "(F)V", "getBatteryStatus", "setBatteryStatus", "getBlackBox", "()Lcom/shakebugs/shake/internal/domain/models/BlackBox;", "setBlackBox", "(Lcom/shakebugs/shake/internal/domain/models/BlackBox;)V", "getBuildVersion", "setBuildVersion", "getChatMessage", "setChatMessage", "getClusterId", "setClusterId", "getCurrentView", "setCurrentView", "getCustomFields", "()Ljava/util/List;", "setCustomFields", "(Ljava/util/List;)V", "getDensity", "setDensity", "getDevice", "setDevice", "getFontScale", "setFontScale", "()Z", "setLowPowerModeEnabled", "(Z)V", "getIssueReportedTime", "setIssueReportedTime", "localFiles", "", "Lcom/shakebugs/shake/report/ShakeFile;", "getLocalFiles", "setLocalFiles", "localScreenshot", "getLocalScreenshot", "setLocalScreenshot", "localVideo", "getLocalVideo", "setLocalVideo", "getLocale", "setLocale", "getMetadata", "()Ljava/util/Map;", "setMetadata", "(Ljava/util/Map;)V", "getNetworkName", "setNetworkName", "getNetworkType", "setNetworkType", "getNfcStatus", "setNfcStatus", "getOrientation", "setOrientation", "getOsVersion", "setOsVersion", "getPermissions", "setPermissions", "getRemoteFiles", "setRemoteFiles", "getRemoteScreenshot", "setRemoteScreenshot", "getRemoteVideo", "setRemoteVideo", "getReportType", "setReportType", "getScreenHeight", "setScreenHeight", "getScreenWidth", "setScreenWidth", "getShakeAppVersion", "setShakeAppVersion", "stackTrace", "getStackTrace", "setStackTrace", "getTags", "()Ljava/util/ArrayList;", "setTags", "(Ljava/util/ArrayList;)V", "getThreads", "setThreads", "getTimezone", "setTimezone", "getUsedAppMemory", "()D", "setUsedAppMemory", "(D)V", "getUsedDiskSpace", "setUsedDiskSpace", "getUsedMemory", "setUsedMemory", "getUserId", "setUserId", "getUserReported", "setUserReported", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component4", "component40", "component41", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "", "getTitle", "hashCode", "isCrashReport", "toString", "shake_productionRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ShakeReport implements Serializable {

    @a
    @c("log")
    private ActivityHistory activityHistory;

    @a
    @c("app_version")
    private String appVersion;

    @a
    @c("authentication")
    private int authentication;

    @a
    @c("available_disk_space")
    private long availableDiskSpace;

    @a
    @c("available_memory")
    private long availableMemory;

    @a
    @c("battery_level")
    private float batteryLevel;

    @a
    @c("battery_status")
    private int batteryStatus;

    @a
    @c("blackbox")
    private BlackBox blackBox;

    @a
    @c("build_version")
    private String buildVersion;

    @a
    @c("chat_message")
    private String chatMessage;

    @a
    @c("cluster_id")
    private String clusterId;

    @a
    @c("current_view")
    private String currentView;

    @a
    @c("custom_fields")
    private List<CustomField> customFields;

    @a
    @c("screen_density")
    private int density;

    @a
    @c("device")
    private String device;

    @a
    @c("font_scale")
    private float fontScale;

    @a
    @c("low_power_mode")
    private boolean isLowPowerModeEnabled;

    @a
    @c("issue_reported_time")
    private String issueReportedTime;
    private List<ShakeFile> localFiles;
    private String localScreenshot;
    private String localVideo;

    @a
    @c("locale")
    private String locale;

    @a
    @c("metadata_")
    private Map<String, String> metadata;

    @a
    @c("network_name")
    private String networkName;

    @a
    @c("network_type")
    private String networkType;

    @a
    @c("nfc")
    private int nfcStatus;

    @a
    @c("device_orientation")
    private int orientation;

    @a
    @c("os_version")
    private String osVersion;

    @a
    @c("permissions")
    private List<? extends Permission> permissions;

    @a
    @c("files")
    private List<RemoteShakeFile> remoteFiles;

    @a
    @c("screenshot_url")
    private String remoteScreenshot;

    @a
    @c("video_url")
    private String remoteVideo;

    @a
    @c("report_type")
    private String reportType;

    @a
    @c("screen_height")
    private String screenHeight;

    @a
    @c("screen_width")
    private String screenWidth;

    @a
    @c(HianalyticsBaseData.SDK_VERSION)
    private String shakeAppVersion;
    private String stackTrace;

    @a
    @c(SentryBaseEvent.JsonKeys.TAGS)
    private ArrayList<String> tags;

    @a
    @c(SentryEvent.JsonKeys.THREADS)
    private List<? extends CrashThread> threads;

    @a
    @c("timezone")
    private String timezone;

    @a
    @c("used_application_memory")
    private double usedAppMemory;

    @a
    @c("used_disk_space")
    private long usedDiskSpace;

    @a
    @c("used_memory")
    private double usedMemory;

    @a
    @c("app_user_id")
    private String userId;

    @a
    @c("user_reported")
    private boolean userReported;

    public ShakeReport() {
        this(null, false, null, null, null, null, null, null, null, null, null, null, null, 0, BitmapDescriptorFactory.HUE_RED, 0, BitmapDescriptorFactory.HUE_RED, false, 0L, 0.0d, 0.0d, 0L, 0L, 0, 0, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, -1, 511, null);
    }

    public static /* synthetic */ ShakeReport copy$default(ShakeReport shakeReport, String str, boolean z5, String str2, List list, List list2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Map map, int i10, float f6, int i11, float f10, boolean z6, long j10, double d7, double d8, long j11, long j12, int i12, int i13, String str10, String str11, String str12, String str13, int i14, String str14, String str15, String str16, BlackBox blackBox, ActivityHistory activityHistory, String str17, ArrayList arrayList, List list3, String str18, List list4, String str19, int i15, int i16, Object obj) {
        String str20 = (i15 & 1) != 0 ? shakeReport.reportType : str;
        return shakeReport.copy(str20, (i15 & 2) != 0 ? shakeReport.userReported : z5, (i15 & 4) != 0 ? shakeReport.userId : str2, (i15 & 8) != 0 ? shakeReport.remoteFiles : list, (i15 & 16) != 0 ? shakeReport.permissions : list2, (i15 & 32) != 0 ? shakeReport.device : str3, (i15 & 64) != 0 ? shakeReport.osVersion : str4, (i15 & 128) != 0 ? shakeReport.timezone : str5, (i15 & 256) != 0 ? shakeReport.locale : str6, (i15 & 512) != 0 ? shakeReport.appVersion : str7, (i15 & 1024) != 0 ? shakeReport.buildVersion : str8, (i15 & 2048) != 0 ? shakeReport.currentView : str9, (i15 & 4096) != 0 ? shakeReport.metadata : map, (i15 & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) != 0 ? shakeReport.batteryStatus : i10, (i15 & 16384) != 0 ? shakeReport.batteryLevel : f6, (i15 & 32768) != 0 ? shakeReport.nfcStatus : i11, (i15 & 65536) != 0 ? shakeReport.fontScale : f10, (i15 & 131072) != 0 ? shakeReport.isLowPowerModeEnabled : z6, (i15 & 262144) != 0 ? shakeReport.availableMemory : j10, (i15 & 524288) != 0 ? shakeReport.usedMemory : d7, (i15 & 1048576) != 0 ? shakeReport.usedAppMemory : d8, (i15 & 2097152) != 0 ? shakeReport.availableDiskSpace : j11, (i15 & 4194304) != 0 ? shakeReport.usedDiskSpace : j12, (i15 & 8388608) != 0 ? shakeReport.orientation : i12, (i15 & 16777216) != 0 ? shakeReport.density : i13, (i15 & 33554432) != 0 ? shakeReport.screenWidth : str10, (i15 & 67108864) != 0 ? shakeReport.screenHeight : str11, (i15 & 134217728) != 0 ? shakeReport.networkName : str12, (i15 & 268435456) != 0 ? shakeReport.networkType : str13, (i15 & 536870912) != 0 ? shakeReport.authentication : i14, (i15 & 1073741824) != 0 ? shakeReport.remoteScreenshot : str14, (i15 & LinearLayoutManager.INVALID_OFFSET) != 0 ? shakeReport.issueReportedTime : str15, (i16 & 1) != 0 ? shakeReport.shakeAppVersion : str16, (i16 & 2) != 0 ? shakeReport.blackBox : blackBox, (i16 & 4) != 0 ? shakeReport.activityHistory : activityHistory, (i16 & 8) != 0 ? shakeReport.remoteVideo : str17, (i16 & 16) != 0 ? shakeReport.tags : arrayList, (i16 & 32) != 0 ? shakeReport.threads : list3, (i16 & 64) != 0 ? shakeReport.clusterId : str18, (i16 & 128) != 0 ? shakeReport.customFields : list4, (i16 & 256) != 0 ? shakeReport.chatMessage : str19);
    }

    /* renamed from: component1, reason: from getter */
    public final String getReportType() {
        return this.reportType;
    }

    /* renamed from: component10, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* renamed from: component11, reason: from getter */
    public final String getBuildVersion() {
        return this.buildVersion;
    }

    /* renamed from: component12, reason: from getter */
    public final String getCurrentView() {
        return this.currentView;
    }

    public final Map<String, String> component13() {
        return this.metadata;
    }

    /* renamed from: component14, reason: from getter */
    public final int getBatteryStatus() {
        return this.batteryStatus;
    }

    /* renamed from: component15, reason: from getter */
    public final float getBatteryLevel() {
        return this.batteryLevel;
    }

    /* renamed from: component16, reason: from getter */
    public final int getNfcStatus() {
        return this.nfcStatus;
    }

    /* renamed from: component17, reason: from getter */
    public final float getFontScale() {
        return this.fontScale;
    }

    /* renamed from: component18, reason: from getter */
    public final boolean getIsLowPowerModeEnabled() {
        return this.isLowPowerModeEnabled;
    }

    /* renamed from: component19, reason: from getter */
    public final long getAvailableMemory() {
        return this.availableMemory;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getUserReported() {
        return this.userReported;
    }

    /* renamed from: component20, reason: from getter */
    public final double getUsedMemory() {
        return this.usedMemory;
    }

    /* renamed from: component21, reason: from getter */
    public final double getUsedAppMemory() {
        return this.usedAppMemory;
    }

    /* renamed from: component22, reason: from getter */
    public final long getAvailableDiskSpace() {
        return this.availableDiskSpace;
    }

    /* renamed from: component23, reason: from getter */
    public final long getUsedDiskSpace() {
        return this.usedDiskSpace;
    }

    /* renamed from: component24, reason: from getter */
    public final int getOrientation() {
        return this.orientation;
    }

    /* renamed from: component25, reason: from getter */
    public final int getDensity() {
        return this.density;
    }

    /* renamed from: component26, reason: from getter */
    public final String getScreenWidth() {
        return this.screenWidth;
    }

    /* renamed from: component27, reason: from getter */
    public final String getScreenHeight() {
        return this.screenHeight;
    }

    /* renamed from: component28, reason: from getter */
    public final String getNetworkName() {
        return this.networkName;
    }

    /* renamed from: component29, reason: from getter */
    public final String getNetworkType() {
        return this.networkType;
    }

    /* renamed from: component3, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* renamed from: component30, reason: from getter */
    public final int getAuthentication() {
        return this.authentication;
    }

    /* renamed from: component31, reason: from getter */
    public final String getRemoteScreenshot() {
        return this.remoteScreenshot;
    }

    /* renamed from: component32, reason: from getter */
    public final String getIssueReportedTime() {
        return this.issueReportedTime;
    }

    /* renamed from: component33, reason: from getter */
    public final String getShakeAppVersion() {
        return this.shakeAppVersion;
    }

    /* renamed from: component34, reason: from getter */
    public final BlackBox getBlackBox() {
        return this.blackBox;
    }

    /* renamed from: component35, reason: from getter */
    public final ActivityHistory getActivityHistory() {
        return this.activityHistory;
    }

    /* renamed from: component36, reason: from getter */
    public final String getRemoteVideo() {
        return this.remoteVideo;
    }

    public final ArrayList<String> component37() {
        return this.tags;
    }

    public final List<CrashThread> component38() {
        return this.threads;
    }

    /* renamed from: component39, reason: from getter */
    public final String getClusterId() {
        return this.clusterId;
    }

    public final List<RemoteShakeFile> component4() {
        return this.remoteFiles;
    }

    public final List<CustomField> component40() {
        return this.customFields;
    }

    /* renamed from: component41, reason: from getter */
    public final String getChatMessage() {
        return this.chatMessage;
    }

    public final List<Permission> component5() {
        return this.permissions;
    }

    /* renamed from: component6, reason: from getter */
    public final String getDevice() {
        return this.device;
    }

    /* renamed from: component7, reason: from getter */
    public final String getOsVersion() {
        return this.osVersion;
    }

    /* renamed from: component8, reason: from getter */
    public final String getTimezone() {
        return this.timezone;
    }

    /* renamed from: component9, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    public final ShakeReport copy(String reportType, boolean userReported, String userId, List<RemoteShakeFile> remoteFiles, List<? extends Permission> permissions, String device, String osVersion, String timezone, String locale, String appVersion, String buildVersion, String currentView, Map<String, String> metadata, int batteryStatus, float batteryLevel, int nfcStatus, float fontScale, boolean isLowPowerModeEnabled, long availableMemory, double usedMemory, double usedAppMemory, long availableDiskSpace, long usedDiskSpace, int orientation, int density, String screenWidth, String screenHeight, String networkName, String networkType, int authentication, String remoteScreenshot, String issueReportedTime, String shakeAppVersion, BlackBox blackBox, ActivityHistory activityHistory, String remoteVideo, ArrayList<String> tags, List<? extends CrashThread> threads, String clusterId, List<CustomField> customFields, String chatMessage) {
        Intrinsics.d(remoteFiles, "remoteFiles");
        Intrinsics.d(permissions, "permissions");
        Intrinsics.d(currentView, "currentView");
        Intrinsics.d(networkName, "networkName");
        Intrinsics.d(networkType, "networkType");
        Intrinsics.d(tags, "tags");
        return new ShakeReport(reportType, userReported, userId, remoteFiles, permissions, device, osVersion, timezone, locale, appVersion, buildVersion, currentView, metadata, batteryStatus, batteryLevel, nfcStatus, fontScale, isLowPowerModeEnabled, availableMemory, usedMemory, usedAppMemory, availableDiskSpace, usedDiskSpace, orientation, density, screenWidth, screenHeight, networkName, networkType, authentication, remoteScreenshot, issueReportedTime, shakeAppVersion, blackBox, activityHistory, remoteVideo, tags, threads, clusterId, customFields, chatMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShakeReport)) {
            return false;
        }
        ShakeReport shakeReport = (ShakeReport) other;
        return Intrinsics.areEqual(this.reportType, shakeReport.reportType) && this.userReported == shakeReport.userReported && Intrinsics.areEqual(this.userId, shakeReport.userId) && Intrinsics.areEqual(this.remoteFiles, shakeReport.remoteFiles) && Intrinsics.areEqual(this.permissions, shakeReport.permissions) && Intrinsics.areEqual(this.device, shakeReport.device) && Intrinsics.areEqual(this.osVersion, shakeReport.osVersion) && Intrinsics.areEqual(this.timezone, shakeReport.timezone) && Intrinsics.areEqual(this.locale, shakeReport.locale) && Intrinsics.areEqual(this.appVersion, shakeReport.appVersion) && Intrinsics.areEqual(this.buildVersion, shakeReport.buildVersion) && Intrinsics.areEqual(this.currentView, shakeReport.currentView) && Intrinsics.areEqual(this.metadata, shakeReport.metadata) && this.batteryStatus == shakeReport.batteryStatus && Float.compare(this.batteryLevel, shakeReport.batteryLevel) == 0 && this.nfcStatus == shakeReport.nfcStatus && Float.compare(this.fontScale, shakeReport.fontScale) == 0 && this.isLowPowerModeEnabled == shakeReport.isLowPowerModeEnabled && this.availableMemory == shakeReport.availableMemory && Double.compare(this.usedMemory, shakeReport.usedMemory) == 0 && Double.compare(this.usedAppMemory, shakeReport.usedAppMemory) == 0 && this.availableDiskSpace == shakeReport.availableDiskSpace && this.usedDiskSpace == shakeReport.usedDiskSpace && this.orientation == shakeReport.orientation && this.density == shakeReport.density && Intrinsics.areEqual(this.screenWidth, shakeReport.screenWidth) && Intrinsics.areEqual(this.screenHeight, shakeReport.screenHeight) && Intrinsics.areEqual(this.networkName, shakeReport.networkName) && Intrinsics.areEqual(this.networkType, shakeReport.networkType) && this.authentication == shakeReport.authentication && Intrinsics.areEqual(this.remoteScreenshot, shakeReport.remoteScreenshot) && Intrinsics.areEqual(this.issueReportedTime, shakeReport.issueReportedTime) && Intrinsics.areEqual(this.shakeAppVersion, shakeReport.shakeAppVersion) && Intrinsics.areEqual(this.blackBox, shakeReport.blackBox) && Intrinsics.areEqual(this.activityHistory, shakeReport.activityHistory) && Intrinsics.areEqual(this.remoteVideo, shakeReport.remoteVideo) && Intrinsics.areEqual(this.tags, shakeReport.tags) && Intrinsics.areEqual(this.threads, shakeReport.threads) && Intrinsics.areEqual(this.clusterId, shakeReport.clusterId) && Intrinsics.areEqual(this.customFields, shakeReport.customFields) && Intrinsics.areEqual(this.chatMessage, shakeReport.chatMessage);
    }

    public final ActivityHistory getActivityHistory() {
        return this.activityHistory;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final int getAuthentication() {
        return this.authentication;
    }

    public final long getAvailableDiskSpace() {
        return this.availableDiskSpace;
    }

    public final long getAvailableMemory() {
        return this.availableMemory;
    }

    public final float getBatteryLevel() {
        return this.batteryLevel;
    }

    public final int getBatteryStatus() {
        return this.batteryStatus;
    }

    public final BlackBox getBlackBox() {
        return this.blackBox;
    }

    public final String getBuildVersion() {
        return this.buildVersion;
    }

    public final String getChatMessage() {
        return this.chatMessage;
    }

    public final String getClusterId() {
        return this.clusterId;
    }

    public final String getCurrentView() {
        return this.currentView;
    }

    public final List<CustomField> getCustomFields() {
        return this.customFields;
    }

    public final int getDensity() {
        return this.density;
    }

    public final String getDevice() {
        return this.device;
    }

    public final float getFontScale() {
        return this.fontScale;
    }

    public final String getIssueReportedTime() {
        return this.issueReportedTime;
    }

    public final List<ShakeFile> getLocalFiles() {
        return this.localFiles;
    }

    public final String getLocalScreenshot() {
        return this.localScreenshot;
    }

    public final String getLocalVideo() {
        return this.localVideo;
    }

    public final String getLocale() {
        return this.locale;
    }

    public final Map<String, String> getMetadata() {
        return this.metadata;
    }

    public final String getNetworkName() {
        return this.networkName;
    }

    public final String getNetworkType() {
        return this.networkType;
    }

    public final int getNfcStatus() {
        return this.nfcStatus;
    }

    public final int getOrientation() {
        return this.orientation;
    }

    public final String getOsVersion() {
        return this.osVersion;
    }

    public final List<Permission> getPermissions() {
        return this.permissions;
    }

    public final List<RemoteShakeFile> getRemoteFiles() {
        return this.remoteFiles;
    }

    public final String getRemoteScreenshot() {
        return this.remoteScreenshot;
    }

    public final String getRemoteVideo() {
        return this.remoteVideo;
    }

    public final String getReportType() {
        return this.reportType;
    }

    public final String getScreenHeight() {
        return this.screenHeight;
    }

    public final String getScreenWidth() {
        return this.screenWidth;
    }

    public final String getShakeAppVersion() {
        return this.shakeAppVersion;
    }

    public final String getStackTrace() {
        return this.stackTrace;
    }

    public final ArrayList<String> getTags() {
        return this.tags;
    }

    public final List<CrashThread> getThreads() {
        return this.threads;
    }

    public final String getTimezone() {
        return this.timezone;
    }

    public final String getTitle() {
        Object obj;
        String value;
        List<CustomField> list = this.customFields;
        if (list == null) {
            return "";
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((CustomField) obj).getType(), "title")) {
                break;
            }
        }
        CustomField customField = (CustomField) obj;
        return (customField == null || (value = customField.getValue()) == null) ? "" : value;
    }

    public final double getUsedAppMemory() {
        return this.usedAppMemory;
    }

    public final long getUsedDiskSpace() {
        return this.usedDiskSpace;
    }

    public final double getUsedMemory() {
        return this.usedMemory;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final boolean getUserReported() {
        return this.userReported;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        String str = this.reportType;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        boolean z5 = this.userReported;
        int i10 = z5;
        if (z5 != 0) {
            i10 = 1;
        }
        int i11 = (hashCode + i10) * 31;
        String str2 = this.userId;
        int g8 = B.g(B.g((i11 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.remoteFiles), 31, this.permissions);
        String str3 = this.device;
        int hashCode2 = (g8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.osVersion;
        int hashCode3 = (hashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.timezone;
        int hashCode4 = (hashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.locale;
        int hashCode5 = (hashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.appVersion;
        int hashCode6 = (hashCode5 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.buildVersion;
        int e10 = C.e((hashCode6 + (str8 == null ? 0 : str8.hashCode())) * 31, 31, this.currentView);
        Map<String, String> map = this.metadata;
        int c2 = AbstractC0032a.c(this.fontScale, B.e(this.nfcStatus, AbstractC0032a.c(this.batteryLevel, B.e(this.batteryStatus, (e10 + (map == null ? 0 : map.hashCode())) * 31, 31), 31), 31), 31);
        boolean z6 = this.isLowPowerModeEnabled;
        int e11 = B.e(this.density, B.e(this.orientation, B.f(B.f(AbstractC0032a.b(this.usedAppMemory, AbstractC0032a.b(this.usedMemory, B.f((c2 + (z6 ? 1 : z6 ? 1 : 0)) * 31, 31, this.availableMemory), 31), 31), 31, this.availableDiskSpace), 31, this.usedDiskSpace), 31), 31);
        String str9 = this.screenWidth;
        int hashCode7 = (e11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.screenHeight;
        int e12 = B.e(this.authentication, C.e(C.e((hashCode7 + (str10 == null ? 0 : str10.hashCode())) * 31, 31, this.networkName), 31, this.networkType), 31);
        String str11 = this.remoteScreenshot;
        int hashCode8 = (e12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.issueReportedTime;
        int hashCode9 = (hashCode8 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.shakeAppVersion;
        int hashCode10 = (hashCode9 + (str13 == null ? 0 : str13.hashCode())) * 31;
        BlackBox blackBox = this.blackBox;
        int hashCode11 = (hashCode10 + (blackBox == null ? 0 : blackBox.hashCode())) * 31;
        ActivityHistory activityHistory = this.activityHistory;
        int hashCode12 = (hashCode11 + (activityHistory == null ? 0 : activityHistory.hashCode())) * 31;
        String str14 = this.remoteVideo;
        int hashCode13 = (this.tags.hashCode() + ((hashCode12 + (str14 == null ? 0 : str14.hashCode())) * 31)) * 31;
        List<? extends CrashThread> list = this.threads;
        int hashCode14 = (hashCode13 + (list == null ? 0 : list.hashCode())) * 31;
        String str15 = this.clusterId;
        int hashCode15 = (hashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        List<CustomField> list2 = this.customFields;
        int hashCode16 = (hashCode15 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str16 = this.chatMessage;
        return hashCode16 + (str16 != null ? str16.hashCode() : 0);
    }

    public final boolean isCrashReport() {
        return Intrinsics.areEqual(this.reportType, ReportType.FATAL.toString()) || Intrinsics.areEqual(this.reportType, ReportType.NON_FATAL.toString());
    }

    public final boolean isLowPowerModeEnabled() {
        return this.isLowPowerModeEnabled;
    }

    public final void setActivityHistory(ActivityHistory activityHistory) {
        this.activityHistory = activityHistory;
    }

    public final void setAppVersion(String str) {
        this.appVersion = str;
    }

    public final void setAuthentication(int i10) {
        this.authentication = i10;
    }

    public final void setAvailableDiskSpace(long j10) {
        this.availableDiskSpace = j10;
    }

    public final void setAvailableMemory(long j10) {
        this.availableMemory = j10;
    }

    public final void setBatteryLevel(float f6) {
        this.batteryLevel = f6;
    }

    public final void setBatteryStatus(int i10) {
        this.batteryStatus = i10;
    }

    public final void setBlackBox(BlackBox blackBox) {
        this.blackBox = blackBox;
    }

    public final void setBuildVersion(String str) {
        this.buildVersion = str;
    }

    public final void setChatMessage(String str) {
        this.chatMessage = str;
    }

    public final void setClusterId(String str) {
        this.clusterId = str;
    }

    public final void setCurrentView(String str) {
        Intrinsics.d(str, "<set-?>");
        this.currentView = str;
    }

    public final void setCustomFields(List<CustomField> list) {
        this.customFields = list;
    }

    public final void setDensity(int i10) {
        this.density = i10;
    }

    public final void setDevice(String str) {
        this.device = str;
    }

    public final void setFontScale(float f6) {
        this.fontScale = f6;
    }

    public final void setIssueReportedTime(String str) {
        this.issueReportedTime = str;
    }

    public final void setLocalFiles(List<ShakeFile> list) {
        Intrinsics.d(list, "<set-?>");
        this.localFiles = list;
    }

    public final void setLocalScreenshot(String str) {
        this.localScreenshot = str;
    }

    public final void setLocalVideo(String str) {
        this.localVideo = str;
    }

    public final void setLocale(String str) {
        this.locale = str;
    }

    public final void setLowPowerModeEnabled(boolean z5) {
        this.isLowPowerModeEnabled = z5;
    }

    public final void setMetadata(Map<String, String> map) {
        this.metadata = map;
    }

    public final void setNetworkName(String str) {
        Intrinsics.d(str, "<set-?>");
        this.networkName = str;
    }

    public final void setNetworkType(String str) {
        Intrinsics.d(str, "<set-?>");
        this.networkType = str;
    }

    public final void setNfcStatus(int i10) {
        this.nfcStatus = i10;
    }

    public final void setOrientation(int i10) {
        this.orientation = i10;
    }

    public final void setOsVersion(String str) {
        this.osVersion = str;
    }

    public final void setPermissions(List<? extends Permission> list) {
        Intrinsics.d(list, "<set-?>");
        this.permissions = list;
    }

    public final void setRemoteFiles(List<RemoteShakeFile> list) {
        Intrinsics.d(list, "<set-?>");
        this.remoteFiles = list;
    }

    public final void setRemoteScreenshot(String str) {
        this.remoteScreenshot = str;
    }

    public final void setRemoteVideo(String str) {
        this.remoteVideo = str;
    }

    public final void setReportType(String str) {
        this.reportType = str;
    }

    public final void setScreenHeight(String str) {
        this.screenHeight = str;
    }

    public final void setScreenWidth(String str) {
        this.screenWidth = str;
    }

    public final void setShakeAppVersion(String str) {
        this.shakeAppVersion = str;
    }

    public final void setStackTrace(String str) {
        this.stackTrace = str;
    }

    public final void setTags(ArrayList<String> arrayList) {
        Intrinsics.d(arrayList, "<set-?>");
        this.tags = arrayList;
    }

    public final void setThreads(List<? extends CrashThread> list) {
        this.threads = list;
    }

    public final void setTimezone(String str) {
        this.timezone = str;
    }

    public final void setUsedAppMemory(double d7) {
        this.usedAppMemory = d7;
    }

    public final void setUsedDiskSpace(long j10) {
        this.usedDiskSpace = j10;
    }

    public final void setUsedMemory(double d7) {
        this.usedMemory = d7;
    }

    public final void setUserId(String str) {
        this.userId = str;
    }

    public final void setUserReported(boolean z5) {
        this.userReported = z5;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ShakeReport(reportType=");
        sb2.append(this.reportType);
        sb2.append(", userReported=");
        sb2.append(this.userReported);
        sb2.append(", userId=");
        sb2.append(this.userId);
        sb2.append(", remoteFiles=");
        sb2.append(this.remoteFiles);
        sb2.append(", permissions=");
        sb2.append(this.permissions);
        sb2.append(", device=");
        sb2.append(this.device);
        sb2.append(", osVersion=");
        sb2.append(this.osVersion);
        sb2.append(", timezone=");
        sb2.append(this.timezone);
        sb2.append(", locale=");
        sb2.append(this.locale);
        sb2.append(", appVersion=");
        sb2.append(this.appVersion);
        sb2.append(", buildVersion=");
        sb2.append(this.buildVersion);
        sb2.append(", currentView=");
        sb2.append(this.currentView);
        sb2.append(", metadata=");
        sb2.append(this.metadata);
        sb2.append(", batteryStatus=");
        sb2.append(this.batteryStatus);
        sb2.append(", batteryLevel=");
        sb2.append(this.batteryLevel);
        sb2.append(", nfcStatus=");
        sb2.append(this.nfcStatus);
        sb2.append(", fontScale=");
        sb2.append(this.fontScale);
        sb2.append(", isLowPowerModeEnabled=");
        sb2.append(this.isLowPowerModeEnabled);
        sb2.append(", availableMemory=");
        sb2.append(this.availableMemory);
        sb2.append(", usedMemory=");
        sb2.append(this.usedMemory);
        sb2.append(", usedAppMemory=");
        sb2.append(this.usedAppMemory);
        sb2.append(", availableDiskSpace=");
        sb2.append(this.availableDiskSpace);
        sb2.append(", usedDiskSpace=");
        sb2.append(this.usedDiskSpace);
        sb2.append(", orientation=");
        sb2.append(this.orientation);
        sb2.append(", density=");
        sb2.append(this.density);
        sb2.append(", screenWidth=");
        sb2.append(this.screenWidth);
        sb2.append(", screenHeight=");
        sb2.append(this.screenHeight);
        sb2.append(", networkName=");
        sb2.append(this.networkName);
        sb2.append(", networkType=");
        sb2.append(this.networkType);
        sb2.append(", authentication=");
        sb2.append(this.authentication);
        sb2.append(", remoteScreenshot=");
        sb2.append(this.remoteScreenshot);
        sb2.append(", issueReportedTime=");
        sb2.append(this.issueReportedTime);
        sb2.append(", shakeAppVersion=");
        sb2.append(this.shakeAppVersion);
        sb2.append(", blackBox=");
        sb2.append(this.blackBox);
        sb2.append(", activityHistory=");
        sb2.append(this.activityHistory);
        sb2.append(", remoteVideo=");
        sb2.append(this.remoteVideo);
        sb2.append(", tags=");
        sb2.append(this.tags);
        sb2.append(", threads=");
        sb2.append(this.threads);
        sb2.append(", clusterId=");
        sb2.append(this.clusterId);
        sb2.append(", customFields=");
        sb2.append(this.customFields);
        sb2.append(", chatMessage=");
        return C.s(sb2, this.chatMessage, ')');
    }

    public ShakeReport(String str, boolean z5, String str2, List<RemoteShakeFile> remoteFiles, List<? extends Permission> permissions, String str3, String str4, String str5, String str6, String str7, String str8, String currentView, Map<String, String> map, int i10, float f6, int i11, float f10, boolean z6, long j10, double d7, double d8, long j11, long j12, int i12, int i13, String str9, String str10, String networkName, String networkType, int i14, String str11, String str12, String str13, BlackBox blackBox, ActivityHistory activityHistory, String str14, ArrayList<String> tags, List<? extends CrashThread> list, String str15, List<CustomField> list2, String str16) {
        Intrinsics.d(remoteFiles, "remoteFiles");
        Intrinsics.d(permissions, "permissions");
        Intrinsics.d(currentView, "currentView");
        Intrinsics.d(networkName, "networkName");
        Intrinsics.d(networkType, "networkType");
        Intrinsics.d(tags, "tags");
        this.reportType = str;
        this.userReported = z5;
        this.userId = str2;
        this.remoteFiles = remoteFiles;
        this.permissions = permissions;
        this.device = str3;
        this.osVersion = str4;
        this.timezone = str5;
        this.locale = str6;
        this.appVersion = str7;
        this.buildVersion = str8;
        this.currentView = currentView;
        this.metadata = map;
        this.batteryStatus = i10;
        this.batteryLevel = f6;
        this.nfcStatus = i11;
        this.fontScale = f10;
        this.isLowPowerModeEnabled = z6;
        this.availableMemory = j10;
        this.usedMemory = d7;
        this.usedAppMemory = d8;
        this.availableDiskSpace = j11;
        this.usedDiskSpace = j12;
        this.orientation = i12;
        this.density = i13;
        this.screenWidth = str9;
        this.screenHeight = str10;
        this.networkName = networkName;
        this.networkType = networkType;
        this.authentication = i14;
        this.remoteScreenshot = str11;
        this.issueReportedTime = str12;
        this.shakeAppVersion = str13;
        this.blackBox = blackBox;
        this.activityHistory = activityHistory;
        this.remoteVideo = str14;
        this.tags = tags;
        this.threads = list;
        this.clusterId = str15;
        this.customFields = list2;
        this.chatMessage = str16;
        this.localFiles = new ArrayList();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ ShakeReport(java.lang.String r46, boolean r47, java.lang.String r48, java.util.List r49, java.util.List r50, java.lang.String r51, java.lang.String r52, java.lang.String r53, java.lang.String r54, java.lang.String r55, java.lang.String r56, java.lang.String r57, java.util.Map r58, int r59, float r60, int r61, float r62, boolean r63, long r64, double r66, double r68, long r70, long r72, int r74, int r75, java.lang.String r76, java.lang.String r77, java.lang.String r78, java.lang.String r79, int r80, java.lang.String r81, java.lang.String r82, java.lang.String r83, com.shakebugs.shake.internal.domain.models.BlackBox r84, com.shakebugs.shake.internal.domain.models.ActivityHistory r85, java.lang.String r86, java.util.ArrayList r87, java.util.List r88, java.lang.String r89, java.util.List r90, java.lang.String r91, int r92, int r93, kotlin.jvm.internal.DefaultConstructorMarker r94) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.domain.models.ShakeReport.<init>(java.lang.String, boolean, java.lang.String, java.util.List, java.util.List, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.Map, int, float, int, float, boolean, long, double, double, long, long, int, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, com.shakebugs.shake.internal.domain.models.BlackBox, com.shakebugs.shake.internal.domain.models.ActivityHistory, java.lang.String, java.util.ArrayList, java.util.List, java.lang.String, java.util.List, java.lang.String, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
