package com.incognia.internal;

import al.C1208a;
import android.content.Context;
import j$.net.URLDecoder;
import j$.net.URLEncoder;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.text.StringsKt;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* loaded from: classes.dex */
public final class uJ5 implements zO {

    /* renamed from: W, reason: collision with root package name */
    public final File f38249W;

    /* renamed from: b, reason: collision with root package name */
    public final String f38250b;

    /* renamed from: f9, reason: collision with root package name */
    public final AtomicLong f38251f9;
    public final AtomicLong sVU;

    public uJ5(Context context, String str, String str2) {
        this.f38250b = str2;
        File file = new File(context.getFilesDir(), str);
        this.f38249W = file;
        file.toString();
        this.f38251f9 = new AtomicLong(0L);
        this.sVU = new AtomicLong(0L);
    }

    @Override // com.incognia.internal.zO
    public final boolean W() {
        return this.f38249W.exists();
    }

    @Override // com.incognia.internal.zO
    public final void b(Map map) {
        FileOutputStream fileOutputStream = new FileOutputStream(this.f38249W, false);
        try {
            ez ezVar = new ez(fileOutputStream);
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(ezVar, StandardCharsets.UTF_8), JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE);
            try {
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    String str2 = (String) entry.getValue();
                    if (str2 == null) {
                        str2 = "";
                    }
                    StringBuilder sb2 = new StringBuilder();
                    Charset charset = StandardCharsets.UTF_8;
                    sb2.append(URLEncoder.encode(str, charset.name()));
                    sb2.append('=');
                    sb2.append(URLEncoder.encode(str2, charset.name()));
                    bufferedWriter.write(sb2.toString());
                    bufferedWriter.newLine();
                }
                Unit unit = Unit.INSTANCE;
                bufferedWriter.close();
                this.f38251f9.addAndGet(ezVar.f37186b.get());
                fileOutputStream.close();
            } finally {
            }
        } finally {
        }
    }

    @Override // com.incognia.internal.zO
    public final s8 f9() {
        return new s8(this.f38250b, this.f38249W.exists() ? this.f38249W.length() : 0L, this.sVU.getAndSet(0L), this.f38251f9.getAndSet(0L));
    }

    @Override // com.incognia.internal.zO
    public final LinkedHashMap sVU() {
        Object m66constructorimpl;
        if (!this.f38249W.exists()) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FileInputStream fileInputStream = new FileInputStream(this.f38249W);
        try {
            Jb jb2 = new Jb(fileInputStream);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(jb2, StandardCharsets.UTF_8), JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE);
            try {
                Iterator it = ((C1208a) al.m.b2(new al.r(3, bufferedReader))).iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        int D12 = StringsKt.D1(str, '=', 0, 6);
                        if (D12 >= 0) {
                            String d22 = StringsKt.d2(D12, str);
                            Charset charset = StandardCharsets.UTF_8;
                            String decode = URLDecoder.decode(d22, charset.name());
                            String decode2 = URLDecoder.decode(str.substring(D12 + 1), charset.name());
                            if (decode2.length() == 0) {
                                decode2 = null;
                            }
                            linkedHashMap.put(decode, decode2);
                        }
                        m66constructorimpl = Result.m66constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        Result.Companion companion2 = Result.INSTANCE;
                        m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
                    }
                    Result.m69exceptionOrNullimpl(m66constructorimpl);
                }
                Unit unit = Unit.INSTANCE;
                bufferedReader.close();
                this.sVU.addAndGet(jb2.f35741b.get());
                fileInputStream.close();
                return linkedHashMap;
            } finally {
            }
        } finally {
        }
    }

    @Override // com.incognia.internal.zO
    public final void b() {
        this.f38249W.delete();
    }
}
