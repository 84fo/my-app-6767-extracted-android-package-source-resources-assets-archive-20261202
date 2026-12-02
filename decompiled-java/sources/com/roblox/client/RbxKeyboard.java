package com.roblox.client;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;
import android.widget.TextView;
import bh.C1250b1;
import bh.C1267f2;
import bh.C1312u0;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.engine.jni.NativeGLInterface;
import com.roblox.engine.jni.model.NativeTextBoxInfo;
import p309nh.C8720e;
import p340ok.C9721q;
import p371q.C10180l;

/* JADX INFO: loaded from: classes2.dex */
public class RbxKeyboard extends C10180l {

    /* JADX INFO: renamed from: g */
    public final String f11493g;

    /* JADX INFO: renamed from: h */
    public long f11494h;

    /* JADX INFO: renamed from: i */
    public boolean f11495i;

    /* JADX INFO: renamed from: j */
    public int f11496j;

    /* JADX INFO: renamed from: k */
    public AutofillManager f11497k;

    /* JADX INFO: renamed from: l */
    public boolean f11498l;

    /* JADX INFO: renamed from: com.roblox.client.RbxKeyboard$a */
    public class C2926a implements TextWatcher {
        public C2926a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            C9721q.m38942b("rbx.glview.text", "onTextChanged() text:" + ((Object) charSequence));
            RbxKeyboard.this.m15174k();
            NativeGLInterface.nativePassText(RbxKeyboard.this.getCurrentTextBox(), charSequence.toString(), false, i10 + i12);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.RbxKeyboard$b */
    public class C2927b implements TextView.OnEditorActionListener {
        public C2927b() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
            C9721q.m38942b("rbx.glview.text", "onEditorAction() text:" + ((Object) textView.getText()));
            RbxKeyboard.this.m15174k();
            NativeGLInterface.nativeReturnPressedFromOnScreenKeyboard(RbxKeyboard.this.getCurrentTextBox());
            if (RbxKeyboard.this.m15170g()) {
                return true;
            }
            NativeGLInterface.nativePassText(RbxKeyboard.this.getCurrentTextBox(), textView.getText().toString(), true, textView.getSelectionStart());
            RbxKeyboard.this.m15168e();
            return true;
        }
    }

    public RbxKeyboard(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11493g = "rbx.glview.text";
    }

    @Override // android.widget.TextView, android.view.View
    public void autofill(AutofillValue autofillValue) {
        super.autofill(autofillValue);
        if (C1336h.m7066a().mo7162N3()) {
            C1312u0.m6890c("autofillActivated", null, null, this.f11496j + BuildConfig.FLAVOR);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m15168e() {
        setCurrentTextBox(0L);
        C1267f2.m6849i(getContext(), this);
        setVisibility(8);
    }

    /* JADX INFO: renamed from: f */
    public void m15169f() {
        if (C1336h.m7066a().mo7133J2()) {
            this.f11497k = (AutofillManager) getContext().getSystemService(AutofillManager.class);
        }
        addTextChangedListener(new C2926a());
        setOnEditorActionListener(new C2927b());
    }

    /* JADX INFO: renamed from: g */
    public boolean m15170g() {
        return this.f11495i;
    }

    public long getCurrentTextBox() {
        return this.f11494h;
    }

    /* JADX INFO: renamed from: h */
    public void m15171h() {
        C9721q.m38948h("rbx.glview.text", "onVrSessionForeground");
        if (C1250b1.m6809q0()) {
            C9721q.m38942b("rbx.glview.text", "Maquettes keyboard release focus only hide triggered.");
            NativeGLInterface.nativeReleaseFocus(this.f11494h);
            this.f11494h = 0L;
        }
    }

    /* JADX INFO: renamed from: i */
    public void m15172i(NativeTextBoxInfo nativeTextBoxInfo, String str) {
        AutofillManager autofillManager;
        if (!C1336h.m7066a().mo7133J2() || (autofillManager = this.f11497k) == null) {
            return;
        }
        autofillManager.cancel();
        boolean z10 = nativeTextBoxInfo != null && (nativeTextBoxInfo.textInputType == 5 || ((C1336h.m7066a().mo7207U0() && nativeTextBoxInfo.textInputType == 6) || ((C1336h.m7066a().mo7428z0() && nativeTextBoxInfo.textInputType == 9) || (C1336h.m7066a().mo7207U0() && C1336h.m7066a().mo7428z0() && nativeTextBoxInfo.textInputType == 10))));
        if (str.isEmpty() && z10) {
            this.f11497k.requestAutofill(this);
        }
    }

    /* JADX INFO: renamed from: j */
    public void m15173j(long j10) {
        NativeGLInterface.nativeReleaseFocus(j10);
    }

    /* JADX INFO: renamed from: k */
    public void m15174k() {
        String string = getText().toString();
        int selectionStart = getSelectionStart();
        C9721q.m38942b("rbx.glview.text", "syncTextboxTextAndCursorPosition() text:" + string + " pos:" + selectionStart);
        NativeGLInterface.syncTextboxTextAndCursorPosition2(string, selectionStart);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x0067  */
    /* JADX WARN: Code duplicated, block: B:22:0x0071  */
    /* JADX WARN: Code duplicated, block: B:23:0x0075  */
    /* JADX WARN: Code duplicated, block: B:24:0x0079  */
    /* JADX WARN: Code duplicated, block: B:31:0x0090  */
    /* JADX INFO: renamed from: l */
    public void m15175l(NativeTextBoxInfo nativeTextBoxInfo) {
        int i10;
        if (nativeTextBoxInfo != null) {
            setTextColor(nativeTextBoxInfo.textColor);
            setManualFocusRelease(nativeTextBoxInfo.manualFocusRelease);
            if (C1336h.m7066a().mo7428z0()) {
                setAutofillHints(null);
            }
            if (C1336h.m7066a().mo7162N3()) {
                this.f11496j = nativeTextBoxInfo.textInputType;
            }
            int i11 = 524289;
            int i12 = 3;
            switch (nativeTextBoxInfo.textInputType) {
                case 1:
                    if (!C1336h.m7066a().mo7301h()) {
                        i11 = 1;
                    } else {
                        i11 = 65;
                    }
                    break;
                case 2:
                case 8:
                    i11 = 2;
                    break;
                case 3:
                    i11 = 33;
                    break;
                case 4:
                    i11 = 3;
                    break;
                case 5:
                    i11 = 129;
                    break;
                case 6:
                    if (C1336h.m7066a().mo7207U0()) {
                        i11 = 524432;
                    } else {
                        i11 = 524433;
                    }
                    break;
                case 7:
                    break;
                case 9:
                    if (!C1336h.m7066a().mo7428z0()) {
                        i11 = 129;
                    } else {
                        setAutofillHints("newPassword");
                        if (C1336h.m7066a().mo7321j5()) {
                            i11 = 524417;
                        }
                    }
                    break;
                case 10:
                    if (C1336h.m7066a().mo7428z0()) {
                        setAutofillHints("newPassword");
                    } else if (C1336h.m7066a().mo7207U0()) {
                        i11 = 524432;
                    } else {
                        i11 = 524433;
                    }
                    break;
                default:
                    i11 = 1;
                    break;
            }
            int i13 = nativeTextBoxInfo.returnKeyType;
            if (i13 == 1) {
                i10 = 6;
            } else if (i13 == 2) {
                i10 = 2;
            } else if (i13 != 3) {
                i10 = 4;
                if (i13 == 4) {
                    i10 = 3;
                }
            } else {
                i10 = 5;
            }
            if (nativeTextBoxInfo.multiline || nativeTextBoxInfo.textWrapped) {
                i11 |= 131072;
            }
            setImeOptions(268435456 | i10);
            if (getInputType() != i11) {
                setInputType(i11);
                setSelection(getText().length());
            }
            int i14 = 0;
            if (C1336h.m7066a().mo7309i0()) {
                if (!nativeTextBoxInfo.editable) {
                    setShowSoftInputOnFocus(false);
                    setCursorVisible(false);
                    if (C1336h.m7066a().mo7317j1()) {
                        C1267f2.m6849i(getContext(), this);
                    }
                    this.f11498l = true;
                } else if (this.f11498l) {
                    setShowSoftInputOnFocus(true);
                    setCursorVisible(true);
                    if (C1336h.m7066a().mo7317j1()) {
                        C1267f2.m6851k(this, 2);
                    }
                    this.f11498l = false;
                }
            }
            int i15 = nativeTextBoxInfo.xAlignment;
            if (i15 != 0) {
                i12 = i15 != 1 ? i15 != 2 ? 0 : 1 : 5;
            }
            int i16 = nativeTextBoxInfo.yAlignment;
            if (i16 == 0) {
                i14 = 48;
            } else if (i16 == 1) {
                i14 = 16;
            } else if (i16 == 2) {
                i14 = 80;
            }
            setGravity(i12 | i14);
        }
    }

    /* JADX INFO: renamed from: m */
    public void m15176m(int i10, float f10, float f11) {
        float fM35729b;
        float f12 = 0.0f;
        if (C8720e.m35732e(this, getContext(), i10)) {
            fM35729b = C8720e.m35729b(i10, getContext());
        } else {
            if (i10 == 4) {
                C8720e.m35731d(this, getContext(), "SourceSansPro-Bold.ttf");
                f12 = 0.04f;
            } else if (i10 != 5) {
                C8720e.m35731d(this, getContext(), "SourceSansPro-Regular.ttf");
            } else {
                C8720e.m35731d(this, getContext(), "SourceSansPro-Light.ttf");
            }
            fM35729b = 0.795f;
        }
        setTextSize(0, f10 * f11 * fM35729b);
        C9721q.m38942b("rbx.glview.text", "using letter spacing = " + f12);
        setLetterSpacing(f12);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onKeyPreIme(int i10, KeyEvent keyEvent) {
        m15174k();
        int keyCode = keyEvent.getKeyCode();
        if (keyCode != 4) {
            switch (keyCode) {
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    return false;
            }
        }
        if (keyEvent.getAction() == 1) {
            m15173j(this.f11494h);
            this.f11494h = 0L;
            setVisibility(8);
            setText(BuildConfig.FLAVOR);
            C1267f2.m6849i(getContext(), this);
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.widget.TextView
    public void onSelectionChanged(int i10, int i11) {
        if (isInEditMode()) {
            return;
        }
        m15174k();
    }

    @Override // p371q.C10180l, android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i10) {
        if (C1336h.m7066a().mo7309i0() && this.f11498l && (i10 == 16908322 || i10 == 16908337 || i10 == 16908320)) {
            return true;
        }
        return super.onTextContextMenuItem(i10);
    }

    public void setCurrentTextBox(long j10) {
        this.f11494h = j10;
    }

    public void setManualFocusRelease(boolean z10) {
        this.f11495i = z10;
    }
}
