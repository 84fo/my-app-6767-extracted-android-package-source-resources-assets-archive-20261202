package com.google.androidgamesdk;

import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.inputmethod.EditorInfo;
import android.widget.FrameLayout;
import androidx.annotation.Keep;
import androidx.core.graphics.Insets;
import androidx.core.view.C0386j;
import androidx.core.view.C0400o0;
import androidx.core.view.InterfaceC0419y;
import androidx.core.view.WindowInsetsCompat;
import com.google.androidgamesdk.gametextinput.C2763a;
import com.google.androidgamesdk.gametextinput.InputConnection;
import com.google.androidgamesdk.gametextinput.State;
import com.google.mlkit.vision.barcode.common.Barcode;
import dalvik.system.BaseDexClassLoader;
import ie.C6511b;
import ie.InterfaceC6510a;
import java.io.File;
import p204j.ActivityC6690b;

/* JADX INFO: loaded from: classes2.dex */
public class GameActivity extends ActivityC6690b implements SurfaceHolder.Callback2, InterfaceC6510a, InterfaceC0419y, ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: O */
    public static GameActivity f10846O;

    /* JADX INFO: renamed from: P */
    public static long f10847P;

    /* JADX INFO: renamed from: E */
    public int f10848E;

    /* JADX INFO: renamed from: F */
    public EditorInfo f10849F;

    /* JADX INFO: renamed from: H */
    public C2760d f10851H;

    /* JADX INFO: renamed from: I */
    public SurfaceHolder f10852I;

    /* JADX INFO: renamed from: K */
    public int f10854K;

    /* JADX INFO: renamed from: L */
    public int f10855L;

    /* JADX INFO: renamed from: M */
    public int f10856M;

    /* JADX INFO: renamed from: N */
    public int f10857N;

    /* JADX INFO: renamed from: G */
    public boolean f10850G = false;

    /* JADX INFO: renamed from: J */
    public final int[] f10853J = new int[2];

    /* JADX INFO: renamed from: com.google.androidgamesdk.GameActivity$a */
    public class ViewOnCapturedPointerListenerC2757a implements View.OnCapturedPointerListener {
        public ViewOnCapturedPointerListenerC2757a() {
        }

        @Override // android.view.View.OnCapturedPointerListener
        public boolean onCapturedPointer(View view, MotionEvent motionEvent) {
            return GameActivity.this.m13723N1(motionEvent);
        }
    }

    /* JADX INFO: renamed from: com.google.androidgamesdk.GameActivity$b */
    public class ViewOnGenericMotionListenerC2758b implements View.OnGenericMotionListener {
        public ViewOnGenericMotionListenerC2758b() {
        }

        @Override // android.view.View.OnGenericMotionListener
        public boolean onGenericMotion(View view, MotionEvent motionEvent) {
            return GameActivity.this.m13723N1(motionEvent);
        }
    }

    /* JADX INFO: renamed from: com.google.androidgamesdk.GameActivity$c */
    public class ViewOnTouchListenerC2759c implements View.OnTouchListener {
        public ViewOnTouchListenerC2759c() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return GameActivity.this.m13723N1(motionEvent);
        }
    }

    /* JADX INFO: renamed from: com.google.androidgamesdk.GameActivity$d */
    public class C2760d extends SurfaceView {

        /* JADX INFO: renamed from: a */
        public InputConnection f10861a;

        public C2760d(GameActivity gameActivity) {
            super(gameActivity);
            EditorInfo editorInfoM13716G1 = gameActivity.m13716G1();
            this.f10861a = new InputConnection(gameActivity, this, new C6511b(editorInfoM13716G1, editorInfoM13716G1.inputType == 0)).setListener(gameActivity);
        }

        @Override // android.view.View
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            if (!this.f10861a.getSoftKeyboardActive()) {
                return null;
            }
            if (editorInfo != null) {
                C2763a.m13725a(this.f10861a.getEditorInfo(), editorInfo);
            }
            return this.f10861a;
        }

        public EditorInfo getEditorInfo() {
            return this.f10861a.getEditorInfo();
        }

        public void setEditorInfo(EditorInfo editorInfo) {
            this.f10861a.setEditorInfo(editorInfo);
        }
    }

    /* JADX INFO: renamed from: F1 */
    public static String m13712F1(File file) {
        if (file != null) {
            return file.getAbsolutePath();
        }
        return null;
    }

    @Override // ie.InterfaceC6510a
    /* JADX INFO: renamed from: B */
    public void mo13713B(State state, boolean z10) {
        if (m13717H1()) {
            return;
        }
        onTextInputEventNative(f10847P, state);
    }

    /* JADX INFO: renamed from: E1 */
    public C2760d m13714E1() {
        return new C2760d(this);
    }

    @Override // ie.InterfaceC6510a
    /* JADX INFO: renamed from: G */
    public void mo13715G(int i10) {
        if (m13717H1()) {
            return;
        }
        onEditorActionNative(f10847P, i10);
    }

    /* JADX INFO: renamed from: G1 */
    public EditorInfo m13716G1() {
        if (this.f10849F == null) {
            EditorInfo editorInfo = new EditorInfo();
            this.f10849F = editorInfo;
            editorInfo.inputType = 1;
            editorInfo.actionId = 6;
            editorInfo.imeOptions = 33554438;
        }
        return this.f10849F;
    }

    /* JADX INFO: renamed from: H1 */
    public final boolean m13717H1() {
        return f10846O != this;
    }

    /* JADX INFO: renamed from: I1 */
    public final boolean m13718I1(WindowInsetsCompat windowInsetsCompat) {
        if (windowInsetsCompat == null) {
            return false;
        }
        return windowInsetsCompat.isVisible(WindowInsetsCompat.Type.ime());
    }

    @Override // androidx.core.view.InterfaceC0419y
    /* JADX INFO: renamed from: J */
    public WindowInsetsCompat mo1838J(View view, WindowInsetsCompat windowInsetsCompat) {
        if (m13717H1()) {
            return windowInsetsCompat;
        }
        m13720K1(windowInsetsCompat.getInsets(WindowInsetsCompat.Type.ime()));
        boolean zM13718I1 = m13718I1(windowInsetsCompat);
        if (zM13718I1 != this.f10850G) {
            this.f10850G = zM13718I1;
            m13722M1(zM13718I1);
        }
        onWindowInsetsChangedNative(f10847P);
        view.onApplyWindowInsets(windowInsetsCompat.toWindowInsets());
        return windowInsetsCompat;
    }

    /* JADX INFO: renamed from: J1 */
    public void m13719J1() {
        C2760d c2760dM13714E1 = m13714E1();
        this.f10851H = c2760dM13714E1;
        if (c2760dM13714E1 == null) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(this);
        int iM2278k = C0400o0.m2278k();
        this.f10848E = iM2278k;
        frameLayout.setId(iM2278k);
        frameLayout.addView(this.f10851H);
        setContentView(frameLayout);
        this.f10851H.getHolder().addCallback(this);
        C0400o0.m2222A0(this.f10851H, this);
    }

    /* JADX INFO: renamed from: K1 */
    public void m13720K1(Insets insets) {
        Log.v("GameActivity", "onImeInsetsChanged from Text Listener");
    }

    /* JADX INFO: renamed from: L1 */
    public void m13721L1() {
        getWindow().setFormat(4);
        getWindow().setSoftInputMode(16);
    }

    /* JADX INFO: renamed from: M1 */
    public void m13722M1(boolean z10) {
        if (m13717H1()) {
            return;
        }
        onSoftwareKeyboardVisibilityChangedNative(f10847P, z10);
    }

    /* JADX INFO: renamed from: N1 */
    public boolean m13723N1(MotionEvent motionEvent) {
        if (m13717H1()) {
            return false;
        }
        int i10 = Build.VERSION.SDK_INT;
        return onTouchEventNative(f10847P, motionEvent, motionEvent.getPointerCount(), motionEvent.getHistorySize(), motionEvent.getDeviceId(), motionEvent.getSource(), motionEvent.getAction(), motionEvent.getEventTime(), motionEvent.getDownTime(), motionEvent.getFlags(), motionEvent.getMetaState(), motionEvent.getActionButton(), motionEvent.getButtonState(), i10 >= 29 ? motionEvent.getClassification() : 0, motionEvent.getEdgeFlags(), motionEvent.getXPrecision(), motionEvent.getYPrecision());
    }

    public native String getDlError();

    @Keep
    public Insets getWaterfallInsets() {
        C0386j displayCutout;
        WindowInsetsCompat windowInsetsCompatM2231F = C0400o0.m2231F(this.f10851H);
        if (windowInsetsCompatM2231F == null || (displayCutout = windowInsetsCompatM2231F.getDisplayCutout()) == null) {
            return null;
        }
        return displayCutout.m2164e();
    }

    @Keep
    public Insets getWindowInsets(int i10) {
        Insets insets;
        WindowInsetsCompat windowInsetsCompatM2231F = C0400o0.m2231F(this.f10851H);
        if (windowInsetsCompatM2231F == null || (insets = windowInsetsCompatM2231F.getInsets(i10)) == Insets.NONE) {
            return null;
        }
        return insets;
    }

    public native long initializeNativeCode(String str, String str2, String str3, AssetManager assetManager, byte[] bArr, Configuration configuration);

    @Override // p204j.ActivityC6690b, p089e.ActivityC3984p, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (m13717H1()) {
            return;
        }
        onConfigurationChangedNative(f10847P, configuration);
    }

    public native void onConfigurationChangedNative(long j10, Configuration configuration);

    public native void onContentRectChangedNative(long j10, int i10, int i11, int i12, int i13);

    @Override // p121f4.ActivityC4929v, p089e.ActivityC3984p, p235k2.ActivityC6952g, android.app.Activity
    public void onCreate(Bundle bundle) {
        PackageManager.NameNotFoundException nameNotFoundException;
        m13719J1();
        C2760d c2760d = this.f10851H;
        if (c2760d != null) {
            c2760d.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }
        m13721L1();
        String str = new String("main");
        try {
            Bundle bundle2 = getPackageManager().getActivityInfo(getIntent().getComponent(), Barcode.FORMAT_ITF).metaData;
            if (bundle2 != null) {
                try {
                    String string = bundle2.getString("android.app.lib_name");
                    if (string != null) {
                        str = string;
                    }
                } catch (PackageManager.NameNotFoundException e10) {
                    nameNotFoundException = e10;
                    throw new RuntimeException("Error getting activity info", nameNotFoundException);
                }
            }
            String str2 = "lib" + str + ".so";
            Log.i("GameActivity", "Looking for library " + str2);
            BaseDexClassLoader baseDexClassLoader = (BaseDexClassLoader) getClassLoader();
            String strFindLibrary = baseDexClassLoader.findLibrary(str);
            if (strFindLibrary != null) {
                Log.i("GameActivity", "Found library " + str2 + ". Loading...");
                System.loadLibrary(str);
            } else {
                if (!str.equals("main")) {
                    throw new IllegalArgumentException("unable to find native library " + str2 + " using classloader: " + baseDexClassLoader.toString());
                }
                Log.i("GameActivity", "Application should have loaded the native library " + str2 + " explicitly by now. ");
            }
            File file = null;
            byte[] byteArray = bundle != null ? bundle.getByteArray("android:native_state") : null;
            File[] externalFilesDirs = getExternalFilesDirs(null);
            if (externalFilesDirs != null && externalFilesDirs.length > 0) {
                file = externalFilesDirs[0];
            }
            long j10 = f10847P;
            if (j10 != 0) {
                terminateNativeCode(j10);
            }
            long jInitializeNativeCode = initializeNativeCode(m13712F1(getFilesDir()), m13712F1(getObbDir()), m13712F1(file), getAssets(), byteArray, getResources().getConfiguration());
            f10847P = jInitializeNativeCode;
            f10846O = this;
            if (jInitializeNativeCode == 0) {
                throw new UnsatisfiedLinkError("Unable to initialize native code \"" + strFindLibrary + "\": " + getDlError());
            }
            C2760d c2760d2 = this.f10851H;
            if (c2760d2 != null) {
                setInputConnectionNative(jInitializeNativeCode, c2760d2.f10861a);
                this.f10851H.setOnCapturedPointerListener(new ViewOnCapturedPointerListenerC2757a());
                this.f10851H.setOnGenericMotionListener(new ViewOnGenericMotionListenerC2758b());
                this.f10851H.setOnTouchListener(new ViewOnTouchListenerC2759c());
            }
            super.onCreate(bundle);
        } catch (PackageManager.NameNotFoundException e11) {
            nameNotFoundException = e11;
        }
    }

    @Override // p204j.ActivityC6690b, p121f4.ActivityC4929v, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (m13717H1()) {
            return;
        }
        f10846O = null;
        if (this.f10852I != null) {
            onSurfaceDestroyedNative(f10847P);
            this.f10852I = null;
        }
        terminateNativeCode(f10847P);
        f10847P = 0L;
    }

    public native void onEditorActionNative(long j10, int i10);

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        if (m13717H1()) {
            return;
        }
        this.f10851H.getLocationInWindow(this.f10853J);
        int width = this.f10851H.getWidth();
        int height = this.f10851H.getHeight();
        int[] iArr = this.f10853J;
        int i10 = iArr[0];
        if (i10 == this.f10854K && iArr[1] == this.f10855L && width == this.f10856M && height == this.f10857N) {
            return;
        }
        this.f10854K = i10;
        int i11 = iArr[1];
        this.f10855L = i11;
        this.f10856M = width;
        this.f10857N = height;
        onContentRectChangedNative(f10847P, i10, i11, width, height);
    }

    @Override // p204j.ActivityC6690b, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (m13717H1()) {
            return false;
        }
        if (onKeyDownNative(f10847P, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    public native boolean onKeyDownNative(long j10, KeyEvent keyEvent);

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (m13717H1()) {
            return false;
        }
        if (onKeyUpNative(f10847P, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i10, keyEvent);
    }

    public native boolean onKeyUpNative(long j10, KeyEvent keyEvent);

    @Override // p121f4.ActivityC4929v, android.app.Activity
    public void onPause() {
        super.onPause();
        if (m13717H1()) {
            return;
        }
        onPauseNative(f10847P);
    }

    public native void onPauseNative(long j10);

    @Override // p121f4.ActivityC4929v, android.app.Activity
    public void onResume() {
        super.onResume();
        if (m13717H1()) {
            return;
        }
        onResumeNative(f10847P);
    }

    public native void onResumeNative(long j10);

    @Override // p089e.ActivityC3984p, p235k2.ActivityC6952g, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        byte[] bArrOnSaveInstanceStateNative;
        super.onSaveInstanceState(bundle);
        if (m13717H1() || (bArrOnSaveInstanceStateNative = onSaveInstanceStateNative(f10847P)) == null) {
            return;
        }
        bundle.putByteArray("android:native_state", bArrOnSaveInstanceStateNative);
    }

    public native byte[] onSaveInstanceStateNative(long j10);

    public native void onSoftwareKeyboardVisibilityChangedNative(long j10, boolean z10);

    @Override // p204j.ActivityC6690b, p121f4.ActivityC4929v, android.app.Activity
    public void onStart() {
        super.onStart();
        if (m13717H1()) {
            return;
        }
        onStartNative(f10847P);
    }

    public native void onStartNative(long j10);

    @Override // p204j.ActivityC6690b, p121f4.ActivityC4929v, android.app.Activity
    public void onStop() {
        super.onStop();
        if (m13717H1()) {
            return;
        }
        onStopNative(f10847P);
    }

    public native void onStopNative(long j10);

    public native void onSurfaceChangedNative(long j10, Surface surface, int i10, int i11, int i12);

    public native void onSurfaceCreatedNative(long j10, Surface surface);

    public native void onSurfaceDestroyedNative(long j10);

    public native void onSurfaceRedrawNeededNative(long j10, Surface surface);

    public native void onTextInputEventNative(long j10, State state);

    public native boolean onTouchEventNative(long j10, MotionEvent motionEvent, int i10, int i11, int i12, int i13, int i14, long j11, long j12, int i15, int i16, int i17, int i18, int i19, int i20, float f10, float f11);

    @Override // p089e.ActivityC3984p, android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        super.onTrimMemory(i10);
        if (m13717H1()) {
            return;
        }
        onTrimMemoryNative(f10847P, i10);
    }

    public native void onTrimMemoryNative(long j10, int i10);

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z10) {
        C2760d c2760d;
        super.onWindowFocusChanged(z10);
        if (m13717H1()) {
            return;
        }
        onWindowFocusChangedNative(f10847P, z10);
        if (!z10 || (c2760d = this.f10851H) == null) {
            return;
        }
        c2760d.setFocusableInTouchMode(true);
        this.f10851H.requestFocus();
    }

    public native void onWindowFocusChangedNative(long j10, boolean z10);

    public native void onWindowInsetsChangedNative(long j10);

    @Keep
    public void setImeEditorInfo(EditorInfo editorInfo) {
        this.f10849F = editorInfo;
        this.f10851H.f10861a.setEditorInfo(editorInfo);
    }

    @Keep
    public void setImeEditorInfoFields(int i10, int i11, int i12) {
        EditorInfo editorInfoM13716G1 = m13716G1();
        editorInfoM13716G1.inputType = i10;
        editorInfoM13716G1.actionId = i11;
        editorInfoM13716G1.imeOptions = i12;
        this.f10851H.f10861a.setEditorInfo(editorInfoM13716G1);
    }

    public native void setInputConnectionNative(long j10, InputConnection inputConnection);

    @Keep
    public void setWindowFlags(int i10, int i11) {
        getWindow().setFlags(i10, i11);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
        if (m13717H1()) {
            return;
        }
        this.f10852I = surfaceHolder;
        onSurfaceChangedNative(f10847P, surfaceHolder.getSurface(), i10, i11, i12);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        if (m13717H1()) {
            return;
        }
        this.f10852I = surfaceHolder;
        onSurfaceCreatedNative(f10847P, surfaceHolder.getSurface());
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        if (m13717H1()) {
            return;
        }
        this.f10852I = null;
        onSurfaceDestroyedNative(f10847P);
    }

    @Override // android.view.SurfaceHolder.Callback2
    public void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
        if (m13717H1()) {
            return;
        }
        this.f10852I = surfaceHolder;
        onSurfaceRedrawNeededNative(f10847P, surfaceHolder.getSurface());
    }

    public native void terminateNativeCode(long j10);
}
