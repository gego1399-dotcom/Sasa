package com.shakebugs.shake.internal.view;

import android.graphics.Paint;
import android.graphics.Path;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes4.dex */
public class CanvasElement implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    Type f41298a;

    /* renamed from: b, reason: collision with root package name */
    float f41299b;

    /* renamed from: c, reason: collision with root package name */
    float f41300c;

    /* renamed from: d, reason: collision with root package name */
    float f41301d;

    /* renamed from: e, reason: collision with root package name */
    float f41302e;

    /* renamed from: f, reason: collision with root package name */
    float f41303f;

    /* renamed from: g, reason: collision with root package name */
    int f41304g;

    /* renamed from: h, reason: collision with root package name */
    int f41305h;

    /* renamed from: i, reason: collision with root package name */
    int f41306i;

    /* renamed from: j, reason: collision with root package name */
    Paint f41307j;

    /* renamed from: k, reason: collision with root package name */
    Path f41308k;

    public enum Type {
        DRAW_CIRCLE,
        DRAW_LINE,
        MOVE_TO,
        LINE_TO,
        RESET,
        PATH
    }

    public CanvasElement(float f6, float f10, float f11, float f12, Paint paint, int i10, int i11, int i12) {
        this.f41298a = Type.DRAW_LINE;
        this.f41299b = f6;
        this.f41300c = f10;
        this.f41301d = f11;
        this.f41302e = f12;
        this.f41307j = paint;
        this.f41304g = i10;
        this.f41305h = i11;
        this.f41306i = i12;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            CanvasElement canvasElement = (CanvasElement) obj;
            if (Float.compare(canvasElement.f41299b, this.f41299b) == 0 && Float.compare(canvasElement.f41300c, this.f41300c) == 0 && Float.compare(canvasElement.f41301d, this.f41301d) == 0 && Float.compare(canvasElement.f41302e, this.f41302e) == 0 && this.f41298a == canvasElement.f41298a && Objects.equals(this.f41308k, canvasElement.f41308k)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.f41298a, Float.valueOf(this.f41299b), Float.valueOf(this.f41300c), Float.valueOf(this.f41301d), Float.valueOf(this.f41302e), this.f41308k);
    }

    public CanvasElement(float f6, float f10, float f11, Paint paint, int i10, int i11, int i12) {
        this.f41298a = Type.DRAW_CIRCLE;
        this.f41299b = f6;
        this.f41300c = f10;
        this.f41303f = f11;
        this.f41307j = paint;
        this.f41304g = i10;
        this.f41305h = i11;
        this.f41306i = i12;
    }

    public CanvasElement(Path path, Paint paint) {
        this.f41298a = Type.PATH;
        this.f41308k = path;
        this.f41307j = paint;
    }
}
