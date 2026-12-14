package com.huawei.hms.maps.model;

import android.os.RemoteException;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.maps.internal.IAnimationListener;
import com.huawei.hms.maps.model.animation.Animation;
import com.huawei.hms.maps.model.animation.AnimationSet;
import com.huawei.hms.maps.model.internal.ICircleDelegate;
import com.huawei.hms.maps.utils.LogM;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public final class Circle {

    /* renamed from: a, reason: collision with root package name */
    private ICircleDelegate f34597a;

    public Circle(ICircleDelegate iCircleDelegate) {
        this.f34597a = iCircleDelegate;
    }

    private void a(Animation animation) {
        try {
            if (animation instanceof AnimationSet) {
                Iterator<Animation> it = ((AnimationSet) animation).getAnimations().iterator();
                while (it.hasNext()) {
                    a(it.next());
                }
            }
            final Animation.AnimationListener listener = animation.getListener();
            this.f34597a.setAnimationListener(listener == null ? null : new IAnimationListener.Stub() { // from class: com.huawei.hms.maps.model.Circle.1
                @Override // com.huawei.hms.maps.internal.IAnimationListener
                public void onAnimationEnd() {
                    Animation.AnimationListener animationListener = listener;
                    if (animationListener != null) {
                        animationListener.onAnimationEnd();
                    }
                }

                @Override // com.huawei.hms.maps.internal.IAnimationListener
                public void onAnimationStart() {
                    Animation.AnimationListener animationListener = listener;
                    if (animationListener != null) {
                        animationListener.onAnimationStart();
                    }
                }
            });
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public boolean clearAnimation() {
        try {
            return this.f34597a.clearAnimation();
        } catch (Exception unused) {
            LogM.e("Circle", "clearAnimation Exception:");
            return false;
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Circle)) {
            return false;
        }
        try {
            return this.f34597a.equalsRemote(((Circle) obj).f34597a);
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public LatLng getCenter() {
        try {
            return this.f34597a.getCenter();
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("getCenter RemoteException: "), "Circle");
            return null;
        }
    }

    public int getFillColor() {
        try {
            return this.f34597a.getFillColor();
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("getFillColor RemoteException: "), "Circle");
            return 0;
        }
    }

    public String getId() {
        try {
            return this.f34597a.getId();
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("getId RemoteException: "), "Circle");
            return null;
        }
    }

    public double getRadius() {
        try {
            return this.f34597a.getRadius();
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("getRadius RemoteException: "), "Circle");
            return 0.0d;
        }
    }

    public int getStrokeColor() {
        try {
            return this.f34597a.getStrokeColor();
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("getStrokeColor RemoteException: "), "Circle");
            return 0;
        }
    }

    public List<PatternItem> getStrokePattern() {
        try {
            return this.f34597a.getStrokePattern();
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("getStrokePattern RemoteException: "), "Circle");
            return null;
        }
    }

    public float getStrokeWidth() {
        try {
            return this.f34597a.getStrokeWidth();
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("getStrokeWidth RemoteException: "), "Circle");
            return BitmapDescriptorFactory.HUE_RED;
        }
    }

    public Object getTag() {
        try {
            return ObjectWrapper.unwrap(this.f34597a.getTag());
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("RemoteException: "), "Circle");
            return null;
        }
    }

    public float getZIndex() {
        try {
            return this.f34597a.getZIndex();
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("getZIndex RemoteException: "), "Circle");
            return -1.0f;
        }
    }

    public int hashCode() {
        try {
            return this.f34597a.hashCodeRemote();
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public boolean isClickable() {
        try {
            return this.f34597a.isClickable();
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("RemoteException: "), "Circle");
            return true;
        }
    }

    public boolean isVisible() {
        try {
            return this.f34597a.isVisible();
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("isVisible RemoteException: "), "Circle");
            return true;
        }
    }

    public void remove() {
        try {
            this.f34597a.remove();
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("remove RemoteException: "), "Circle");
        }
    }

    public void setAnimation(Animation animation) {
        if (animation == null) {
            throw new IllegalArgumentException("animation cannot be null.");
        }
        try {
            a(animation);
            this.f34597a.setAnimation(animation);
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public void setCenter(LatLng latLng) {
        if (latLng == null) {
            throw new NullPointerException("Circle center cannot be null");
        }
        try {
            this.f34597a.setCenter(latLng);
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("setCenter RemoteException: "), "Circle");
        }
    }

    public void setClickable(boolean z5) {
        try {
            this.f34597a.setClickable(z5);
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("setClickable RemoteException: "), "Circle");
        }
    }

    public void setFillColor(int i10) {
        try {
            this.f34597a.setFillColor(i10);
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("setFillColor RemoteException: "), "Circle");
        }
    }

    public void setRadius(double d7) {
        try {
            this.f34597a.setRadius(d7);
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("setRadius RemoteException: "), "Circle");
        }
    }

    public void setStrokeColor(int i10) {
        try {
            this.f34597a.setStrokeColor(i10);
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("setStrokeColor RemoteException: "), "Circle");
        }
    }

    public void setStrokePattern(List<PatternItem> list) {
        try {
            this.f34597a.setStrokePattern(list);
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("setStrokePattern RemoteException: "), "Circle");
        }
    }

    public void setStrokeWidth(float f6) {
        if (f6 < BitmapDescriptorFactory.HUE_RED) {
            throw new IllegalArgumentException("Circle strokeWidth value is illegal ,this value must be non-negative");
        }
        try {
            this.f34597a.setStrokeWidth(f6);
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("setStrokeWidth RemoteException: "), "Circle");
        }
    }

    public <T> void setTag(T t9) {
        try {
            this.f34597a.setTag(ObjectWrapper.wrap(t9));
        } catch (RemoteException e10) {
            AbstractC1704b.t(e10, new StringBuilder("RemoteException: "), "Circle");
        }
    }

    public void setVisible(boolean z5) {
        try {
            this.f34597a.setVisible(z5);
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("setVisible RemoteException: "), "Circle");
        }
    }

    public void setZIndex(float f6) {
        try {
            this.f34597a.setZIndex(f6);
        } catch (RemoteException e10) {
            AbstractC1704b.j(e10, new StringBuilder("setZIndex RemoteException: "), "Circle");
        }
    }

    public void startAnimation() {
        try {
            this.f34597a.startAnimation();
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }
}
