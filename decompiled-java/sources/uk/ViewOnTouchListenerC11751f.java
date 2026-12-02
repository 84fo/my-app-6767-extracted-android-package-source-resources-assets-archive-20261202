package uk;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.hardware.input.InputManager;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.OrientationEventListener;
import android.view.SurfaceView;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import bh.C1250b1;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import com.roblox.engine.jni.InputTraceBridge;
import com.roblox.engine.jni.NativeInputInterface;
import com.roblox.platform.util.DeviceUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p121f4.ActivityC4929v;
import p340ok.C9721q;

/* JADX INFO: renamed from: uk.f */
/* JADX INFO: loaded from: classes2.dex */
public class ViewOnTouchListenerC11751f implements View.OnTouchListener, C11754i.a, C11755j.a, SensorEventListener {

    /* JADX INFO: renamed from: F */
    public static int[] f42997F = {96, 97, 99, 100, 19, 20, 21, 22, 103, MlKitException.MODEL_HASH_MISMATCH, 106, 107, 109, 108};

    /* JADX INFO: renamed from: G */
    public static int[] f42998G = {19, 20, 21, 22, 23, 4, 183, 184, 185, 186};

    /* JADX INFO: renamed from: A */
    public final Activity f42999A;

    /* JADX INFO: renamed from: B */
    public f f43000B;

    /* JADX INFO: renamed from: D */
    public boolean f43002D;

    /* JADX INFO: renamed from: E */
    public VelocityTracker f43003E;

    /* JADX INFO: renamed from: a */
    public SurfaceView f43004a;

    /* JADX INFO: renamed from: b */
    public boolean f43005b;

    /* JADX INFO: renamed from: c */
    public GestureDetector f43006c;

    /* JADX INFO: renamed from: d */
    public g f43007d;

    /* JADX INFO: renamed from: e */
    public C11754i f43008e;

    /* JADX INFO: renamed from: f */
    public C11755j f43009f;

    /* JADX INFO: renamed from: h */
    public SensorManager f43011h;

    /* JADX INFO: renamed from: i */
    public Sensor f43012i;

    /* JADX INFO: renamed from: j */
    public Sensor f43013j;

    /* JADX INFO: renamed from: k */
    public OrientationEventListener f43014k;

    /* JADX INFO: renamed from: y */
    public InputManager f43028y;

    /* JADX INFO: renamed from: g */
    public SparseArray<h> f43010g = new SparseArray<>();

    /* JADX INFO: renamed from: l */
    public boolean f43015l = false;

    /* JADX INFO: renamed from: m */
    public float f43016m = 0.0f;

    /* JADX INFO: renamed from: n */
    public float f43017n = 0.0f;

    /* JADX INFO: renamed from: o */
    public boolean f43018o = false;

    /* JADX INFO: renamed from: p */
    public boolean f43019p = false;

    /* JADX INFO: renamed from: q */
    public float f43020q = 1.0f;

    /* JADX INFO: renamed from: r */
    public final float[] f43021r = new float[4];

    /* JADX INFO: renamed from: s */
    public final float[] f43022s = new float[9];

    /* JADX INFO: renamed from: t */
    public final float[] f43023t = new float[3];

    /* JADX INFO: renamed from: u */
    public final float[] f43024u = new float[3];

    /* JADX INFO: renamed from: v */
    public final float[] f43025v = new float[3];

    /* JADX INFO: renamed from: w */
    public final Set<Integer> f43026w = new HashSet();

    /* JADX INFO: renamed from: x */
    public final Set<Integer> f43027x = new HashSet();

    /* JADX INFO: renamed from: z */
    public InputManager.InputDeviceListener f43029z = null;

    /* JADX INFO: renamed from: C */
    public final List<Integer> f43001C = new ArrayList();

    /* JADX INFO: renamed from: uk.f$a */
    public class a extends OrientationEventListener {
        public a(Context context, int i10) {
            super(context, i10);
        }

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int i10) {
            ViewOnTouchListenerC11751f.this.m45519J();
        }
    }

    /* JADX INFO: renamed from: uk.f$b */
    public class b implements InputManager.InputDeviceListener {
        public b() {
        }

        @Override // android.hardware.input.InputManager.InputDeviceListener
        public void onInputDeviceAdded(int i10) {
            ViewOnTouchListenerC11751f.this.m45525s(i10);
        }

        @Override // android.hardware.input.InputManager.InputDeviceListener
        public void onInputDeviceChanged(int i10) {
            ViewOnTouchListenerC11751f.this.m45526t(i10);
        }

        @Override // android.hardware.input.InputManager.InputDeviceListener
        public void onInputDeviceRemoved(int i10) {
            ViewOnTouchListenerC11751f.this.m45527u(i10);
        }
    }

    /* JADX INFO: renamed from: uk.f$c */
    public class c implements View.OnKeyListener {
        public c() {
        }

        /* JADX WARN: Code duplicated, block: B:29:0x005b A[FALL_THROUGH, PHI: r7
          0x005b: PHI (r7v1 int) = (r7v0 int), (r7v2 int), (r7v0 int), (r7v0 int), (r7v0 int), (r7v0 int), (r7v0 int), (r7v0 int), (r7v0 int) binds: [B:7:0x001f, B:27:0x0058, B:11:0x0027, B:13:0x002b, B:15:0x002f, B:17:0x0033, B:18:0x0035, B:19:0x0038, B:20:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:31:0x0066  */
        /* JADX WARN: Code duplicated, block: B:32:0x0068  */
        /* JADX WARN: Code duplicated, block: B:35:0x006f  */
        /* JADX WARN: Code duplicated, block: B:38:0x0077  */
        /* JADX WARN: Code duplicated, block: B:40:0x007a A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:43:0x007f  */
        /* JADX WARN: Code duplicated, block: B:46:0x0086  */
        /* JADX WARN: Code duplicated, block: B:49:0x008d  */
        /* JADX WARN: Code duplicated, block: B:51:0x0096 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:52:0x0098  */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0058, code lost:
        
            if (r7 == 82) goto L28;
         */
        @Override // android.view.View.OnKeyListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean onKey(View view, int i10, KeyEvent keyEvent) {
            int source;
            boolean z10;
            boolean z11;
            boolean z12;
            int i11;
            int deviceId;
            InputDevice device = keyEvent.getDevice();
            if (device == null) {
                C9721q.m38942b("rbx.input", "Key event is from a disconnected device for keyCode: " + i10);
                return false;
            }
            if (i10 != 4) {
                if (i10 != 82) {
                    if (i10 != 96 && i10 != 97 && i10 != 99 && i10 != 100) {
                        switch (i10) {
                            default:
                                switch (i10) {
                                    default:
                                        switch (i10) {
                                            case 183:
                                            case 184:
                                            case 185:
                                            case 186:
                                                break;
                                            default:
                                                return false;
                                        }
                                    case MlKitException.MODEL_HASH_MISMATCH /* 102 */:
                                    case 103:
                                    case 104:
                                    case 105:
                                    case 106:
                                    case 107:
                                    case 108:
                                    case 109:
                                        source = keyEvent.getSource();
                                        if ((16778240 & source) != 0) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        if (C1250b1.m6815t0() || (source & 33554944) == 0) {
                                            z11 = false;
                                        } else {
                                            z11 = true;
                                        }
                                        if (!z10 || z11) {
                                            z12 = true;
                                        } else {
                                            z12 = false;
                                        }
                                        i11 = keyEvent.getAction() == 0 ? 1 : 0;
                                        deviceId = keyEvent.getDeviceId();
                                        if (z10) {
                                            ViewOnTouchListenerC11751f.this.m45522o(deviceId);
                                            NativeInputInterface.nativeGamepadButtonEvent(deviceId, i10, i11);
                                            return z12;
                                        }
                                        if (z11) {
                                            ViewOnTouchListenerC11751f.this.m45523p(deviceId);
                                            NativeInputInterface.nativeTVRemoteButtonEvent(deviceId, i10, i11);
                                        }
                                        return z12;
                                }
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                                source = keyEvent.getSource();
                                if ((16778240 & source) != 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (C1250b1.m6815t0()) {
                                    z11 = false;
                                } else {
                                    z11 = false;
                                }
                                if (z10) {
                                    z12 = true;
                                } else {
                                    z12 = true;
                                }
                                if (keyEvent.getAction() == 0) {
                                }
                                deviceId = keyEvent.getDeviceId();
                                if (z10) {
                                    ViewOnTouchListenerC11751f.this.m45522o(deviceId);
                                    NativeInputInterface.nativeGamepadButtonEvent(deviceId, i10, i11);
                                    return z12;
                                }
                                if (z11) {
                                    ViewOnTouchListenerC11751f.this.m45523p(deviceId);
                                    NativeInputInterface.nativeTVRemoteButtonEvent(deviceId, i10, i11);
                                }
                                return z12;
                        }
                    }
                } else if ((device.getSources() & 50332689) == 50332689 && !device.hasKeys(108)[0]) {
                    i10 = 108;
                }
            }
            source = keyEvent.getSource();
            if ((16778240 & source) != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (C1250b1.m6815t0()) {
                z11 = false;
            } else {
                z11 = false;
            }
            if (z10) {
                z12 = true;
            } else {
                z12 = true;
            }
            if (keyEvent.getAction() == 0) {
            }
            deviceId = keyEvent.getDeviceId();
            if (z10) {
                ViewOnTouchListenerC11751f.this.m45522o(deviceId);
                NativeInputInterface.nativeGamepadButtonEvent(deviceId, i10, i11);
                return z12;
            }
            if (z11) {
                ViewOnTouchListenerC11751f.this.m45523p(deviceId);
                NativeInputInterface.nativeTVRemoteButtonEvent(deviceId, i10, i11);
            }
            return z12;
        }
    }

    /* JADX INFO: renamed from: uk.f$d */
    public class d implements View.OnCapturedPointerListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ SurfaceView f43033a;

        public d(SurfaceView surfaceView) {
            this.f43033a = surfaceView;
        }

        @Override // android.view.View.OnCapturedPointerListener
        public boolean onCapturedPointer(View view, MotionEvent motionEvent) {
            if (NativeInputInterface.nativeGetMainWindowIsMouseLockedCenter() || !this.f43033a.hasPointerCapture()) {
                return ViewOnTouchListenerC11751f.this.m45531z(motionEvent);
            }
            this.f43033a.releasePointerCapture();
            return false;
        }
    }

    /* JADX INFO: renamed from: uk.f$e */
    public class e implements View.OnGenericMotionListener {

        /* JADX INFO: renamed from: a */
        public float[] f43035a = new float[8];

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ SurfaceView f43036b;

        public e(SurfaceView surfaceView) {
            this.f43036b = surfaceView;
        }

        /* JADX INFO: renamed from: a */
        public final float m45532a(MotionEvent motionEvent, InputDevice inputDevice, int i10, int i11) {
            InputDevice.MotionRange motionRange = inputDevice.getMotionRange(i10, motionEvent.getSource());
            if (motionRange == null) {
                return 0.0f;
            }
            float flat = motionRange.getFlat();
            float axisValue = i11 < 0 ? motionEvent.getAxisValue(i10) : motionEvent.getHistoricalAxisValue(i10, i11);
            if (Math.abs(axisValue) > flat) {
                return axisValue;
            }
            return 0.0f;
        }

        /* JADX INFO: renamed from: b */
        public final void m45533b(MotionEvent motionEvent, int i10) {
            InputDevice device = motionEvent.getDevice();
            if (device == null) {
                return;
            }
            this.f43035a[0] = m45532a(motionEvent, device, 0, i10);
            this.f43035a[1] = m45532a(motionEvent, device, 1, i10);
            this.f43035a[2] = m45532a(motionEvent, device, 11, i10);
            this.f43035a[3] = m45532a(motionEvent, device, 14, i10);
            this.f43035a[4] = Math.max(m45532a(motionEvent, device, 17, i10), m45532a(motionEvent, device, 23, i10));
            this.f43035a[5] = Math.max(m45532a(motionEvent, device, 18, i10), m45532a(motionEvent, device, 22, i10));
            this.f43035a[6] = m45532a(motionEvent, device, 15, i10);
            this.f43035a[7] = m45532a(motionEvent, device, 16, i10);
        }

        @Override // android.view.View.OnGenericMotionListener
        public boolean onGenericMotion(View view, MotionEvent motionEvent) {
            if ((motionEvent.getSource() & 8194) == 8194 || (motionEvent.getSource() & 1048584) == 1048584) {
                if (!NativeInputInterface.nativeGetMainWindowIsMouseLockedCenter() || this.f43036b.hasPointerCapture()) {
                    return ViewOnTouchListenerC11751f.this.m45530y(motionEvent);
                }
                this.f43036b.requestPointerCapture();
                return false;
            }
            if ((motionEvent.getSource() & 1025) != 1025 && (motionEvent.getSource() & 16777232) != 16777232) {
                return false;
            }
            if (motionEvent.getDevice() == null) {
                C9721q.m38942b("rbx.input", "Motion event is from a disconnected device");
                return false;
            }
            int historySize = motionEvent.getHistorySize();
            for (int i10 = 0; i10 < historySize; i10++) {
                m45533b(motionEvent, i10);
            }
            m45533b(motionEvent, -1);
            int deviceId = motionEvent.getDeviceId();
            ViewOnTouchListenerC11751f.this.m45522o(deviceId);
            int i11 = 0;
            while (true) {
                float[] fArr = this.f43035a;
                if (i11 >= fArr.length) {
                    return true;
                }
                switch (i11) {
                    case 0:
                        NativeInputInterface.nativeGamepadAxisEvent(deviceId, 0, fArr[0], -fArr[1], 0.0f);
                        break;
                    case 1:
                        NativeInputInterface.nativeGamepadAxisEvent(deviceId, 1, fArr[0], -fArr[1], 0.0f);
                        break;
                    case 2:
                        NativeInputInterface.nativeGamepadAxisEvent(deviceId, 11, fArr[2], -fArr[3], 0.0f);
                        break;
                    case 3:
                        NativeInputInterface.nativeGamepadAxisEvent(deviceId, 14, fArr[2], -fArr[3], 0.0f);
                        break;
                    case 4:
                        NativeInputInterface.nativeGamepadAxisEvent(deviceId, 17, 0.0f, 0.0f, fArr[4]);
                        break;
                    case 5:
                        NativeInputInterface.nativeGamepadAxisEvent(deviceId, 18, 0.0f, 0.0f, fArr[5]);
                        break;
                    case 6:
                        NativeInputInterface.nativeGamepadAxisEvent(deviceId, 15, 0.0f, 0.0f, fArr[6]);
                        break;
                    case 7:
                        NativeInputInterface.nativeGamepadAxisEvent(deviceId, 16, 0.0f, 0.0f, -fArr[7]);
                        break;
                }
                i11++;
            }
        }
    }

    /* JADX INFO: renamed from: uk.f$f */
    public interface f {
        /* JADX INFO: renamed from: b */
        boolean mo21051b();
    }

    /* JADX INFO: renamed from: uk.f$g */
    public final class g implements GestureDetector.OnGestureListener {

        /* JADX INFO: renamed from: a */
        public int f43038a;

        /* JADX INFO: renamed from: b */
        public int f43039b;

        /* JADX INFO: renamed from: c */
        public int f43040c;

        /* JADX INFO: renamed from: d */
        public int f43041d;

        /* JADX INFO: renamed from: e */
        public int f43042e;

        /* JADX INFO: renamed from: f */
        public int f43043f;

        /* JADX INFO: renamed from: g */
        public VelocityTracker f43044g;

        /* JADX INFO: renamed from: a */
        public void m45534a() {
            this.f43039b = -1;
            VelocityTracker velocityTracker = this.f43044g;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f43044g = null;
            }
            ViewOnTouchListenerC11751f.this.f43019p = false;
            NativeInputInterface.nativePassPanGestureWithVelocity(2, this.f43040c, this.f43041d, this.f43042e, this.f43043f, 0.0f, 0.0f);
        }

        /* JADX INFO: renamed from: b */
        public void m45535b(MotionEvent motionEvent) {
            if (C1336h.m7066a().mo7295g0()) {
                this.f43039b = -1;
                VelocityTracker velocityTracker = this.f43044g;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.f43044g = null;
                }
                ViewOnTouchListenerC11751f.this.f43019p = false;
                NativeInputInterface.nativePassPanGestureMultitouch(2, ViewOnTouchListenerC11751f.m45508r(motionEvent, ViewOnTouchListenerC11751f.this.m45524q()), this.f43042e, this.f43043f, 0.0f, 0.0f);
            }
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            if (motionEvent == null || motionEvent2 == null || (motionEvent.getSource() & 8194) == 8194) {
                return false;
            }
            try {
                float fM45524q = ViewOnTouchListenerC11751f.this.m45524q();
                int x5 = (int) (motionEvent2.getX() / fM45524q);
                int y10 = (int) (motionEvent2.getY() / fM45524q);
                int x10 = (int) (motionEvent.getX() / fM45524q);
                int y11 = (int) (motionEvent.getY() / fM45524q);
                float f12 = y10 - y11;
                float f13 = x5 - x10;
                if (Math.abs(f13) > Math.abs(f12)) {
                    if (Math.abs(f13) > 50.0f && Math.abs(f10) > 50.0f) {
                        if (f13 > 0.0f) {
                            ViewOnTouchListenerC11751f.this.m45512C(x10, y11);
                        } else {
                            ViewOnTouchListenerC11751f.this.m45511B(x10, y11);
                        }
                    }
                } else if (Math.abs(f12) > 50.0f && Math.abs(f11) > 50.0f) {
                    if (f12 > 0.0f) {
                        ViewOnTouchListenerC11751f.this.m45510A(x10, y11);
                    } else {
                        ViewOnTouchListenerC11751f.this.m45513D(x10, y11);
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if ((motionEvent.getSource() & 8194) == 8194) {
                return;
            }
            this.f43038a = motionEvent.getPointerId(motionEvent.getActionIndex());
            float fM45524q = ViewOnTouchListenerC11751f.this.m45524q();
            NativeInputInterface.nativePassLongPressGesture(0, motionEvent.getX() / fM45524q, motionEvent.getY() / fM45524q);
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            boolean z10;
            float xVelocity;
            float yVelocity;
            if (motionEvent != null && motionEvent2 != null) {
                if (this.f43039b == -1) {
                    z10 = true;
                    ViewOnTouchListenerC11751f.this.f43019p = true;
                } else {
                    z10 = false;
                }
                this.f43039b = motionEvent2.getPointerId(motionEvent2.getActionIndex());
                float fM45524q = ViewOnTouchListenerC11751f.this.m45524q();
                int i10 = this.f43040c;
                int i11 = this.f43041d;
                this.f43040c = (int) (motionEvent2.getX() / fM45524q);
                this.f43041d = (int) (motionEvent2.getY() / fM45524q);
                int x5 = (int) (motionEvent.getX() / fM45524q);
                int y10 = (int) (motionEvent.getY() / fM45524q);
                this.f43042e = this.f43040c - x5;
                this.f43043f = this.f43041d - y10;
                if ((motionEvent.getSource() & 8194) == 8194) {
                    if (z10) {
                        i10 = this.f43040c;
                        i11 = this.f43041d;
                    }
                    NativeInputInterface.nativePassMousePan(x5, y10, ((this.f43040c - i10) * 7.0f) / (ViewOnTouchListenerC11751f.this.f43004a.getWidth() / fM45524q), ((this.f43041d - i11) * 7.0f) / (ViewOnTouchListenerC11751f.this.f43004a.getHeight() / fM45524q));
                    return false;
                }
                if (z10) {
                    if (C1336h.m7066a().mo7295g0()) {
                        NativeInputInterface.nativePassPanGestureMultitouch(0, ViewOnTouchListenerC11751f.m45508r(motionEvent2, fM45524q), this.f43042e, this.f43043f, 0.0f, 0.0f);
                    } else {
                        NativeInputInterface.nativePassPanGestureWithVelocity(0, this.f43040c, this.f43041d, this.f43042e, this.f43043f, 0.0f, 0.0f);
                    }
                    if (this.f43044g == null) {
                        this.f43044g = VelocityTracker.obtain();
                    }
                    this.f43044g.addMovement(motionEvent2);
                } else {
                    VelocityTracker velocityTracker = this.f43044g;
                    if (velocityTracker != null) {
                        velocityTracker.addMovement(motionEvent2);
                        this.f43044g.computeCurrentVelocity(1000);
                        xVelocity = this.f43044g.getXVelocity() / fM45524q;
                        yVelocity = this.f43044g.getYVelocity() / fM45524q;
                    } else {
                        xVelocity = 0.0f;
                        yVelocity = 0.0f;
                    }
                    if (C1336h.m7066a().mo7295g0()) {
                        NativeInputInterface.nativePassPanGestureMultitouch(1, ViewOnTouchListenerC11751f.m45508r(motionEvent2, fM45524q), this.f43042e, this.f43043f, xVelocity, yVelocity);
                    } else {
                        NativeInputInterface.nativePassPanGestureWithVelocity(1, this.f43040c, this.f43041d, this.f43042e, this.f43043f, xVelocity, yVelocity);
                    }
                }
            }
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onShowPress(MotionEvent motionEvent) {
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            if ((motionEvent.getSource() & 8194) == 8194) {
                return false;
            }
            float fM45524q = ViewOnTouchListenerC11751f.this.m45524q();
            NativeInputInterface.nativePassTapGesture((int) (motionEvent.getX() / fM45524q), (int) (motionEvent.getY() / fM45524q));
            return false;
        }

        public g() {
            this.f43038a = -1;
            this.f43039b = -1;
            this.f43040c = 0;
            this.f43041d = 0;
            this.f43042e = 0;
            this.f43043f = 0;
        }
    }

    /* JADX INFO: renamed from: uk.f$h */
    public class h {

        /* JADX INFO: renamed from: a */
        public float f43046a;

        /* JADX INFO: renamed from: b */
        public float f43047b;

        /* JADX INFO: renamed from: c */
        public int f43048c;

        /* JADX INFO: renamed from: d */
        public float f43049d;

        /* JADX INFO: renamed from: e */
        public float f43050e;

        /* JADX INFO: renamed from: f */
        public int f43051f;

        public h() {
        }

        /* JADX INFO: renamed from: a */
        public int m45536a() {
            return this.f43048c;
        }

        /* JADX INFO: renamed from: b */
        public float m45537b() {
            return this.f43046a;
        }

        /* JADX INFO: renamed from: c */
        public float m45538c() {
            return this.f43047b;
        }

        /* JADX INFO: renamed from: d */
        public void m45539d(int i10) {
            this.f43051f = this.f43048c;
            this.f43048c = i10;
        }

        /* JADX INFO: renamed from: e */
        public void m45540e(float f10) {
            this.f43049d = this.f43046a;
            this.f43046a = f10;
        }

        /* JADX INFO: renamed from: f */
        public void m45541f(float f10) {
            this.f43050e = this.f43047b;
            this.f43047b = f10;
        }
    }

    public ViewOnTouchListenerC11751f(@NonNull Activity activity, SurfaceView surfaceView, f fVar) {
        this.f43004a = null;
        this.f43005b = true;
        this.f43006c = null;
        this.f43007d = null;
        this.f43008e = null;
        this.f43009f = null;
        this.f43011h = null;
        this.f43012i = null;
        this.f43013j = null;
        this.f43014k = null;
        this.f43004a = surfaceView;
        InputTraceBridge.attach(surfaceView);
        this.f42999A = activity;
        boolean zHasSystemFeature = activity.getPackageManager().hasSystemFeature("android.hardware.touchscreen");
        this.f43005b = zHasSystemFeature;
        this.f43000B = fVar;
        if (zHasSystemFeature || !C1250b1.m6809q0()) {
            this.f43007d = new g();
            this.f43006c = new GestureDetector(activity, this.f43007d);
            this.f43008e = new C11754i(this);
            this.f43009f = new C11755j(this);
        }
        m45516G(surfaceView);
        this.f43011h = (SensorManager) activity.getBaseContext().getSystemService("sensor");
        this.f43028y = (InputManager) activity.getBaseContext().getSystemService("input");
        m45528v();
        this.f43012i = this.f43011h.getDefaultSensor(1);
        Sensor defaultSensor = this.f43011h.getDefaultSensor(11);
        this.f43013j = defaultSensor;
        if (defaultSensor != null) {
            NativeInputInterface.nativeSetGyroscopeEnabled(true);
        }
        if (this.f43012i != null) {
            NativeInputInterface.nativeSetAccelerometerEnabled(true);
        }
        a aVar = new a(activity, 3);
        this.f43014k = aVar;
        if (aVar.canDetectOrientation()) {
            this.f43014k.enable();
        }
        this.f43002D = C1336h.m7066a().mo7398u5();
    }

    /* JADX INFO: renamed from: n */
    public static float[] m45507n(int i10, float[] fArr) {
        int[] iArr = new int[][]{new int[]{1, -1, 0, 1}, new int[]{-1, -1, 1, 0}, new int[]{-1, 1, 0, 1}, new int[]{1, 1, 1, 0}}[i10];
        return new float[]{iArr[0] * fArr[iArr[2]], iArr[1] * fArr[iArr[3]], fArr[2]};
    }

    /* JADX INFO: renamed from: r */
    public static float[] m45508r(MotionEvent motionEvent, float f10) {
        int pointerCount = motionEvent.getPointerCount();
        float[] fArr = new float[pointerCount * 2];
        for (int i10 = 0; i10 < pointerCount; i10++) {
            int i11 = i10 * 2;
            fArr[i11] = motionEvent.getX(i10) / f10;
            fArr[i11 + 1] = motionEvent.getY(i10) / f10;
        }
        return fArr;
    }

    /* JADX INFO: renamed from: x */
    public static int m45509x(String str) {
        if (str == null || str.isEmpty()) {
            return 0;
        }
        String upperCase = str.toUpperCase(Locale.ROOT);
        if (upperCase.contains("XBOX")) {
            return 3;
        }
        if (upperCase.contains("DUALSENSE") || upperCase.contains("PS5")) {
            return 2;
        }
        return (upperCase.contains("DUALSHOCK") || upperCase.contains("PS4") || upperCase.contains("PLAYSTATION")) ? 1 : 0;
    }

    /* JADX INFO: renamed from: A */
    public void m45510A(int i10, int i11) {
        NativeInputInterface.nativePassSwipeGesture(1, i10, i11);
    }

    /* JADX INFO: renamed from: B */
    public void m45511B(int i10, int i11) {
        NativeInputInterface.nativePassSwipeGesture(2, i10, i11);
    }

    /* JADX INFO: renamed from: C */
    public void m45512C(int i10, int i11) {
        NativeInputInterface.nativePassSwipeGesture(0, i10, i11);
    }

    /* JADX INFO: renamed from: D */
    public void m45513D(int i10, int i11) {
        NativeInputInterface.nativePassSwipeGesture(3, i10, i11);
    }

    /* JADX INFO: renamed from: E */
    public final void m45514E(int i10, int i11) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        boolean[] zArrHasKeys = new boolean[f42997F.length];
        InputDevice inputDevice = this.f43028y.getInputDevice(i10);
        if (inputDevice != null) {
            zArrHasKeys = inputDevice.hasKeys(f42997F);
        }
        for (int i12 = 0; i12 < zArrHasKeys.length; i12++) {
            map.put(Integer.valueOf(f42997F[i12]), Boolean.valueOf(zArrHasKeys[i12]));
        }
        Boolean bool = Boolean.FALSE;
        map2.put(0, bool);
        map2.put(1, bool);
        map2.put(11, bool);
        map2.put(14, bool);
        map2.put(23, bool);
        map2.put(22, bool);
        map2.put(17, bool);
        map2.put(18, bool);
        map2.put(15, bool);
        map2.put(16, bool);
        InputDevice device = InputDevice.getDevice(i10);
        if (device != null) {
            Iterator<InputDevice.MotionRange> it = device.getMotionRanges().iterator();
            while (it.hasNext()) {
                map2.put(Integer.valueOf(it.next().getAxis()), Boolean.TRUE);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            NativeInputInterface.nativeSetGamepadSupportedKeyWithGamepadType(i10, ((Integer) entry.getKey()).intValue(), ((Boolean) entry.getValue()).booleanValue(), i11);
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            Integer num = (Integer) entry2.getKey();
            Boolean bool2 = (Boolean) entry2.getValue();
            NativeInputInterface.nativeSetGamepadSupportedMotionWithGamepadType(i10, num.intValue(), -1, bool2.booleanValue(), i11);
            if (num.intValue() == 15 || num.intValue() == 16) {
                NativeInputInterface.nativeSetGamepadSupportedMotionWithGamepadType(i10, num.intValue(), 1, bool2.booleanValue(), i11);
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m45515F(int i10) {
        boolean[] zArrHasKeys = new boolean[f42998G.length];
        InputDevice inputDevice = this.f43028y.getInputDevice(i10);
        if (inputDevice != null) {
            zArrHasKeys = inputDevice.hasKeys(f42998G);
        }
        for (int i11 = 0; i11 < zArrHasKeys.length; i11++) {
            NativeInputInterface.nativeSetTVRemoteSupportedKey(i10, f42998G[i11], zArrHasKeys[i11]);
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m45516G(final SurfaceView surfaceView) {
        surfaceView.setOnKeyListener(new c());
        surfaceView.setOnCapturedPointerListener(new d(surfaceView));
        this.f42999A.getWindow().getDecorView().getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: uk.e
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z10) {
                this.f42995a.m45529w(surfaceView, z10);
            }
        });
        surfaceView.setOnGenericMotionListener(new e(surfaceView));
    }

    /* JADX INFO: renamed from: H */
    public void m45517H(boolean z10) {
        if (!this.f43015l) {
            this.f43015l = z10;
        }
        if (this.f43015l) {
            this.f43011h.registerListener(this, this.f43013j, 1);
            this.f43011h.registerListener(this, this.f43012i, 1);
        }
    }

    /* JADX INFO: renamed from: I */
    public void m45518I() {
        this.f43011h.unregisterListener(this);
    }

    /* JADX INFO: renamed from: J */
    public final void m45519J() {
        Activity activity = this.f42999A;
        if (activity == null) {
            return;
        }
        WindowManager windowManager = activity.getWindowManager();
        int rotation = windowManager.getDefaultDisplay().getRotation();
        int i10 = 0;
        Point point = new Point(0, 0);
        windowManager.getDefaultDisplay().getSize(point);
        if (point.x < point.y) {
            i10 = 3;
        } else if (rotation == 0 || rotation == 2 ? rotation != 2 : rotation != 3) {
            i10 = 1;
        }
        NativeInputInterface.nativeUpdateScreenOrientation(i10);
    }

    @Override // uk.C11754i.a
    /* JADX INFO: renamed from: a */
    public void mo45520a(C11754i c11754i) {
        float fM45549b = c11754i.m45549b();
        int iM45552e = c11754i.m45552e();
        Point pointM45550c = c11754i.m45550c();
        Point pointM45551d = c11754i.m45551d();
        NativeInputInterface.nativePassRotateGesture(iM45552e, fM45549b, 0.0f, pointM45550c.x, pointM45550c.y, pointM45551d.x, pointM45551d.y);
    }

    @Override // uk.C11755j.a
    /* JADX INFO: renamed from: b */
    public void mo45521b(C11755j c11755j) {
        Point pointM45554a = c11755j.m45554a();
        Point pointM45555b = c11755j.m45555b();
        float fM45556c = c11755j.m45556c();
        int iM45557d = c11755j.m45557d();
        float fM45524q = m45524q();
        this.f43019p = true;
        if (iM45557d == 0) {
            this.f43020q = 1.0f;
        }
        if (this.f43018o) {
            NativeInputInterface.nativePassMousePinch(pointM45554a.x / fM45524q, pointM45554a.y / fM45524q, (fM45556c - this.f43020q) * 3.5f);
        } else {
            NativeInputInterface.nativePassPinchGesture(iM45557d, fM45556c, 0.0f, (int) (pointM45554a.x / fM45524q), (int) (pointM45554a.y / fM45524q), (int) (pointM45555b.x / fM45524q), (int) (pointM45555b.y / fM45524q));
        }
        this.f43020q = fM45556c;
    }

    /* JADX INFO: renamed from: o */
    public final void m45522o(int i10) {
        if (this.f43028y.getInputDevice(i10) == null) {
            C9721q.m38942b("rbx.input", "inputDevice is null for device ID: " + i10);
            return;
        }
        if (this.f43026w.add(Integer.valueOf(i10))) {
            InputDevice inputDevice = this.f43028y.getInputDevice(i10);
            int iM45509x = m45509x(inputDevice != null ? inputDevice.getName() : BuildConfig.FLAVOR);
            m45514E(i10, iM45509x);
            NativeInputInterface.nativeGamepadConnectEventWithGamepadType(i10, iM45509x);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        int rotation = ((WindowManager) this.f42999A.getBaseContext().getSystemService("window")).getDefaultDisplay().getRotation();
        if (sensorEvent.sensor.getType() == 11) {
            SensorManager.getQuaternionFromVector(this.f43021r, m45507n(rotation, sensorEvent.values));
            SensorManager.getRotationMatrixFromVector(this.f43022s, this.f43021r);
            SensorManager.getOrientation(this.f43022s, this.f43023t);
            float[] fArr = this.f43023t;
            float f10 = fArr[0];
            float f11 = fArr[1];
            float f12 = fArr[2];
            float[] fArr2 = this.f43021r;
            NativeInputInterface.nativePassGyroscopeChange(f10, f11, f12, fArr2[0], fArr2[2], fArr2[3], fArr2[1]);
            return;
        }
        if (sensorEvent.sensor.getType() == 1) {
            float[] fArr3 = this.f43024u;
            float f13 = fArr3[0] * 0.8f;
            float[] fArr4 = sensorEvent.values;
            float f14 = f13 + (fArr4[0] * 0.19999999f);
            fArr3[0] = f14;
            float f15 = (fArr3[1] * 0.8f) + (fArr4[1] * 0.19999999f);
            fArr3[1] = f15;
            float f16 = (fArr3[2] * 0.8f) + (fArr4[2] * 0.19999999f);
            fArr3[2] = f16;
            float[] fArr5 = this.f43025v;
            fArr5[0] = fArr4[0] - f14;
            fArr5[1] = fArr4[1] - f15;
            fArr5[2] = fArr4[2] - f16;
            float[] fArrM45507n = m45507n(rotation, fArr5);
            float[] fArrM45507n2 = m45507n(rotation, this.f43024u);
            NativeInputInterface.nativePassAccelerometerChange(-fArrM45507n[1], fArrM45507n[2], fArrM45507n[0]);
            NativeInputInterface.nativePassGravityChange(-fArrM45507n2[1], -fArrM45507n2[2], fArrM45507n2[0]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:101:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:103:0x0200  */
    /* JADX WARN: Code duplicated, block: B:109:0x022f  */
    /* JADX WARN: Code duplicated, block: B:135:0x02af  */
    /* JADX WARN: Code duplicated, block: B:140:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:141:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:147:0x02fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:148:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:168:0x0304 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0151  */
    /* JADX WARN: Code duplicated, block: B:77:0x0156  */
    /* JADX WARN: Code duplicated, block: B:80:0x0176  */
    /* JADX WARN: Code duplicated, block: B:83:0x018c  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:88:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:90:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:91:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:92:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:94:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:95:0x01da  */
    /* JADX WARN: Code duplicated, block: B:97:0x01de  */
    /* JADX WARN: Code duplicated, block: B:99:0x01e8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r10v9 */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int i10;
        int i11;
        ?? Mo21051b;
        f fVar;
        VelocityTracker velocityTracker;
        h hVar;
        g gVar;
        float x5;
        float y10;
        g gVar2;
        f fVar2;
        int historySize;
        int i12 = 0;
        boolean z10 = (motionEvent.getSource() & 8194) == 8194;
        boolean z11 = z10 && motionEvent.getToolType(0) == 1;
        this.f43018o = z11;
        if (z10 && !z11) {
            if (motionEvent.getButtonState() != 0) {
                return m45530y(motionEvent);
            }
            int historySize2 = motionEvent.getHistorySize();
            if (historySize2 > 0) {
                float y11 = (motionEvent.getY() / m45524q()) - (motionEvent.getHistoricalY(0, historySize2 - 1) / m45524q());
                if (y11 != 0.0f) {
                    NativeInputInterface.nativePassMouseWheel(this.f43016m, this.f43017n, y11);
                }
            }
            return true;
        }
        if (C1250b1.m6809q0() && !this.f43005b) {
            return false;
        }
        if (!z10) {
            InputTraceBridge.onTouchEvent(motionEvent);
        }
        int actionIndex = motionEvent.getActionIndex();
        int pointerId = motionEvent.getPointerId(actionIndex);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            if (C1336h.m7066a().mo7395u2()) {
                view.requestUnbufferedDispatch(motionEvent);
            }
            h hVar2 = new h();
            float fM45524q = m45524q();
            hVar2.m45540e(motionEvent.getX(actionIndex) / fM45524q);
            hVar2.m45541f(motionEvent.getY(actionIndex) / fM45524q);
            i10 = 0;
            hVar2.m45539d(0);
            this.f43010g.put(pointerId, hVar2);
            if (this.f43002D && !z10) {
                if (this.f43003E == null) {
                    this.f43003E = VelocityTracker.obtain();
                }
                this.f43003E.addMovement(motionEvent);
            }
        } else if (actionMasked == 1) {
            velocityTracker = this.f43003E;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
                if (actionMasked != 3) {
                    this.f43003E.computeCurrentVelocity(1000);
                    float fM45524q2 = m45524q();
                    NativeInputInterface.nativePassTouchEndVelocity(pointerId, this.f43003E.getXVelocity(pointerId) / fM45524q2, this.f43003E.getYVelocity(pointerId) / fM45524q2);
                }
                if (actionMasked != 1 || actionMasked == 3) {
                    this.f43003E.recycle();
                    this.f43003E = null;
                }
            }
            hVar = this.f43010g.get(pointerId);
            this.f43019p = false;
            if (hVar == null) {
                float fM45524q3 = m45524q();
                x5 = motionEvent.getX(actionIndex) / fM45524q3;
                y10 = motionEvent.getY(actionIndex) / fM45524q3;
                gVar2 = this.f43007d;
                if (pointerId == gVar2.f43038a) {
                    gVar2.f43038a = -1;
                    NativeInputInterface.nativePassLongPressGesture(2, x5, y10);
                } else if (pointerId == gVar2.f43039b) {
                    if (C1336h.m7066a().mo7295g0()) {
                        this.f43007d.m45535b(motionEvent);
                    } else {
                        this.f43007d.m45534a();
                    }
                }
            } else {
                hVar.m45539d(2);
                gVar = this.f43007d;
                if (pointerId == gVar.f43038a) {
                    gVar.f43038a = -1;
                    NativeInputInterface.nativePassLongPressGesture(2, hVar.m45537b(), hVar.m45538c());
                } else if (pointerId == gVar.f43039b) {
                    if (C1336h.m7066a().mo7295g0()) {
                        this.f43007d.m45535b(motionEvent);
                    } else {
                        this.f43007d.m45534a();
                    }
                }
            }
            i10 = 0;
        } else if (actionMasked != 2) {
            if (actionMasked != 3) {
                if (actionMasked == 5) {
                    if (C1336h.m7066a().mo7395u2()) {
                        view.requestUnbufferedDispatch(motionEvent);
                    }
                    h hVar3 = new h();
                    float fM45524q4 = m45524q();
                    hVar3.m45540e(motionEvent.getX(actionIndex) / fM45524q4);
                    hVar3.m45541f(motionEvent.getY(actionIndex) / fM45524q4);
                    i10 = 0;
                    hVar3.m45539d(0);
                    this.f43010g.put(pointerId, hVar3);
                    if (this.f43002D) {
                        if (this.f43003E == null) {
                            this.f43003E = VelocityTracker.obtain();
                        }
                        this.f43003E.addMovement(motionEvent);
                    }
                } else if (actionMasked != 6) {
                    i10 = 0;
                }
            }
            velocityTracker = this.f43003E;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
                if (actionMasked != 3) {
                    this.f43003E.computeCurrentVelocity(1000);
                    float fM45524q5 = m45524q();
                    NativeInputInterface.nativePassTouchEndVelocity(pointerId, this.f43003E.getXVelocity(pointerId) / fM45524q5, this.f43003E.getYVelocity(pointerId) / fM45524q5);
                }
                if (actionMasked != 1) {
                    this.f43003E.recycle();
                    this.f43003E = null;
                } else {
                    this.f43003E.recycle();
                    this.f43003E = null;
                }
            }
            hVar = this.f43010g.get(pointerId);
            this.f43019p = false;
            if (hVar == null) {
                float fM45524q6 = m45524q();
                x5 = motionEvent.getX(actionIndex) / fM45524q6;
                y10 = motionEvent.getY(actionIndex) / fM45524q6;
                gVar2 = this.f43007d;
                if (pointerId == gVar2.f43038a) {
                    gVar2.f43038a = -1;
                    NativeInputInterface.nativePassLongPressGesture(2, x5, y10);
                } else if (pointerId == gVar2.f43039b) {
                    if (C1336h.m7066a().mo7295g0()) {
                        this.f43007d.m45535b(motionEvent);
                    } else {
                        this.f43007d.m45534a();
                    }
                }
            } else {
                hVar.m45539d(2);
                gVar = this.f43007d;
                if (pointerId == gVar.f43038a) {
                    gVar.f43038a = -1;
                    NativeInputInterface.nativePassLongPressGesture(2, hVar.m45537b(), hVar.m45538c());
                } else if (pointerId == gVar.f43039b) {
                    if (C1336h.m7066a().mo7295g0()) {
                        this.f43007d.m45535b(motionEvent);
                    } else {
                        this.f43007d.m45534a();
                    }
                }
            }
            i10 = 0;
        } else {
            VelocityTracker velocityTracker2 = this.f43003E;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            if (C1336h.m7066a().mo7264c0() && !z10 && (fVar2 = this.f43000B) != null && fVar2.mo21051b() && (historySize = motionEvent.getHistorySize()) > 0) {
                float fM45524q7 = m45524q();
                int width = (int) (this.f43004a.getWidth() / fM45524q7);
                int height = (int) (this.f43004a.getHeight() / fM45524q7);
                int size = this.f43010g.size();
                int i13 = historySize * size;
                int[] iArr = new int[i13];
                float[] fArr = new float[i13 * 2];
                int i14 = 0;
                int i15 = 0;
                while (i14 < historySize) {
                    for (int i16 = i12; i16 < size; i16++) {
                        int iKeyAt = this.f43010g.keyAt(i16);
                        try {
                            int iFindPointerIndex = motionEvent.findPointerIndex(iKeyAt);
                            iArr[i15] = iKeyAt;
                            int i17 = i15 * 2;
                            fArr[i17] = motionEvent.getHistoricalX(iFindPointerIndex, i14) / fM45524q7;
                            fArr[i17 + 1] = motionEvent.getHistoricalY(iFindPointerIndex, i14) / fM45524q7;
                            i15++;
                        } catch (IllegalArgumentException unused) {
                        }
                    }
                    i14++;
                    i12 = 0;
                }
                if (i15 > 0) {
                    NativeInputInterface.nativePassInputBatch(iArr, fArr, i15, 1, width, height);
                }
            }
            for (int i18 = 0; i18 < this.f43010g.size(); i18++) {
                try {
                    int iKeyAt2 = this.f43010g.keyAt(i18);
                    int iFindPointerIndex2 = motionEvent.findPointerIndex(iKeyAt2);
                    h hVar4 = this.f43010g.get(iKeyAt2);
                    float fM45524q8 = m45524q();
                    hVar4.m45540e(motionEvent.getX(iFindPointerIndex2) / fM45524q8);
                    hVar4.m45541f(motionEvent.getY(iFindPointerIndex2) / fM45524q8);
                    hVar4.m45539d(1);
                    if (iKeyAt2 == this.f43007d.f43038a) {
                        NativeInputInterface.nativePassLongPressGesture(1, hVar4.m45537b(), hVar4.m45538c());
                    }
                } catch (IllegalArgumentException unused2) {
                }
            }
            i10 = 0;
        }
        this.f43001C.clear();
        int size2 = this.f43010g.size();
        for (int i19 = i10; i19 < size2; i19++) {
            int iKeyAt3 = this.f43010g.keyAt(i19);
            h hVarValueAt = this.f43010g.valueAt(i19);
            if (hVarValueAt.m45536a() == 2) {
                this.f43001C.add(Integer.valueOf(iKeyAt3));
            } else {
                if (hVarValueAt.m45536a() != hVarValueAt.f43051f ? !(hVarValueAt.m45536a() != 1 || hVarValueAt.f43051f != 0 || hVarValueAt.m45537b() != hVarValueAt.f43049d || hVarValueAt.m45538c() != hVarValueAt.f43050e) : !(hVarValueAt.m45537b() != hVarValueAt.f43049d || hVarValueAt.m45538c() != hVarValueAt.f43050e)) {
                    i11 = i10;
                }
                if (C1336h.m7066a().mo7235Y0()) {
                    fVar = this.f43000B;
                    if (fVar == null && fVar.mo21051b()) {
                        Mo21051b = 1;
                    } else {
                        Mo21051b = i10;
                    }
                } else {
                    Mo21051b = this.f43000B.mo21051b();
                }
                if (i11 == 0 && Mo21051b != 0) {
                    float fM45524q9 = m45524q();
                    int width2 = (int) (this.f43004a.getWidth() / fM45524q9);
                    int height2 = (int) (this.f43004a.getHeight() / fM45524q9);
                    hVarValueAt.f43049d = hVarValueAt.m45537b();
                    hVarValueAt.f43050e = hVarValueAt.m45538c();
                    if (!z10) {
                        NativeInputInterface.nativePassInput(iKeyAt3, hVarValueAt.m45537b(), hVarValueAt.m45538c(), hVarValueAt.m45536a(), width2, height2);
                    }
                } else if (Mo21051b == 0) {
                    C9721q.m38951k("rbx.input", "nativePassInput not ready or already passed event");
                }
            }
            i11 = 1;
            if (C1336h.m7066a().mo7235Y0()) {
                fVar = this.f43000B;
                if (fVar == null) {
                    Mo21051b = i10;
                } else {
                    Mo21051b = i10;
                }
            } else {
                Mo21051b = this.f43000B.mo21051b();
            }
            if (i11 == 0) {
                if (Mo21051b == 0) {
                    C9721q.m38951k("rbx.input", "nativePassInput not ready or already passed event");
                }
            } else if (Mo21051b == 0) {
                C9721q.m38951k("rbx.input", "nativePassInput not ready or already passed event");
            }
        }
        Iterator<Integer> it = this.f43001C.iterator();
        while (it.hasNext()) {
            this.f43010g.remove(it.next().intValue());
        }
        this.f43009f.m45558e(motionEvent);
        this.f43006c.onTouchEvent(motionEvent);
        this.f43008e.m45553f(motionEvent);
        if (z10) {
            m45530y(motionEvent);
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final void m45523p(int i10) {
        if (this.f43028y.getInputDevice(i10) == null) {
            C9721q.m38942b("rbx.input", "inputDevice is null for device ID: " + i10);
            return;
        }
        if (this.f43027x.add(Integer.valueOf(i10))) {
            m45515F(i10);
            NativeInputInterface.nativeTVRemoteConnectEvent(i10);
        }
    }

    /* JADX INFO: renamed from: q */
    public final float m45524q() {
        return DeviceUtils.getScreenDensity(this.f42999A);
    }

    /* JADX INFO: renamed from: s */
    public final void m45525s(int i10) {
    }

    /* JADX INFO: renamed from: t */
    public final void m45526t(int i10) {
    }

    /* JADX INFO: renamed from: u */
    public final void m45527u(int i10) {
        if (this.f43026w.remove(Integer.valueOf(i10))) {
            m45514E(i10, 0);
            NativeInputInterface.nativeGamepadDisconnectEvent(i10);
        }
        if (this.f43027x.remove(Integer.valueOf(i10))) {
            m45515F(i10);
            NativeInputInterface.nativeTVRemoteDisconnectEvent(i10);
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m45528v() {
        b bVar = new b();
        this.f43029z = bVar;
        this.f43028y.registerInputDeviceListener(bVar, null);
    }

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ void m45529w(SurfaceView surfaceView, boolean z10) {
        if (z10) {
            if (!C1336h.m7066a().mo7229X1()) {
                surfaceView.requestFocus();
                return;
            }
            Activity activity = this.f42999A;
            if ((activity instanceof ActivityC4929v) && ((ActivityC4929v) activity).m23624l1().m23358u0() == 0) {
                surfaceView.requestFocus();
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public boolean m45530y(MotionEvent motionEvent) {
        if (this.f43019p) {
            return true;
        }
        if (motionEvent.getActionMasked() == 7 || motionEvent.getActionMasked() == 2) {
            float x5 = motionEvent.getX() / m45524q();
            float y10 = motionEvent.getY() / m45524q();
            float f10 = x5 - this.f43016m;
            float f11 = y10 - this.f43017n;
            this.f43016m = x5;
            this.f43017n = y10;
            NativeInputInterface.nativePassMouseMove(x5, y10, f10, f11);
            return true;
        }
        if (motionEvent.getActionMasked() == 11) {
            NativeInputInterface.nativePassMouseButton(this.f43016m, this.f43017n, true, motionEvent.getActionButton() - 1);
            return true;
        }
        if (motionEvent.getActionMasked() == 12) {
            NativeInputInterface.nativePassMouseButton(this.f43016m, this.f43017n, false, motionEvent.getActionButton() - 1);
            return true;
        }
        if (motionEvent.getActionMasked() != 8) {
            return motionEvent.getActionMasked() == 0;
        }
        float f12 = this.f43016m;
        if (f12 <= 0.0f) {
            f12 = 0.0f;
        }
        float f13 = this.f43017n;
        NativeInputInterface.nativePassMouseWheel(f12, f13 > 0.0f ? f13 : 0.0f, motionEvent.getAxisValue(9));
        return true;
    }

    /* JADX INFO: renamed from: z */
    public boolean m45531z(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 7 && motionEvent.getActionMasked() != 2) {
            return m45530y(motionEvent);
        }
        float axisValue = motionEvent.getAxisValue(27) / m45524q();
        float axisValue2 = motionEvent.getAxisValue(28) / m45524q();
        if (!C1336h.m7066a().mo7130J()) {
            this.f43016m += axisValue;
            this.f43017n += axisValue2;
        }
        NativeInputInterface.nativePassMouseMove(this.f43016m, this.f43017n, axisValue, axisValue2);
        return true;
    }
}
