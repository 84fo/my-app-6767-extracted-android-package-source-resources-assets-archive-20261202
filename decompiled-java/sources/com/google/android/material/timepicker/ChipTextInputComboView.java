package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Configuration;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.C0400o0;
import bd.C1199n;
import bd.C1203r;
import com.google.android.material.chip.Chip;
import com.google.android.material.textfield.TextInputLayout;
import p217jc.C6837f;
import p217jc.C6839h;

/* JADX INFO: loaded from: classes2.dex */
class ChipTextInputComboView extends FrameLayout implements Checkable {

    /* JADX INFO: renamed from: a */
    public final Chip f10741a;

    /* JADX INFO: renamed from: b */
    public final TextInputLayout f10742b;

    /* JADX INFO: renamed from: c */
    public final EditText f10743c;

    /* JADX INFO: renamed from: d */
    public TextWatcher f10744d;

    /* JADX INFO: renamed from: e */
    public TextView f10745e;

    /* JADX INFO: renamed from: com.google.android.material.timepicker.ChipTextInputComboView$b */
    public class C2732b extends C1199n {
        public C2732b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable)) {
                ChipTextInputComboView.this.f10741a.setText(ChipTextInputComboView.this.m13629c("00"));
                return;
            }
            String strM13629c = ChipTextInputComboView.this.m13629c(editable);
            Chip chip = ChipTextInputComboView.this.f10741a;
            if (TextUtils.isEmpty(strM13629c)) {
                strM13629c = ChipTextInputComboView.this.m13629c("00");
            }
            chip.setText(strM13629c);
        }
    }

    public ChipTextInputComboView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: c */
    public final String m13629c(CharSequence charSequence) {
        return C2746e.m13671a(getResources(), charSequence);
    }

    /* JADX INFO: renamed from: d */
    public final void m13630d() {
        this.f10743c.setImeHintLocales(getContext().getResources().getConfiguration().getLocales());
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f10741a.isChecked();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m13630d();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        this.f10741a.setChecked(z10);
        this.f10743c.setVisibility(z10 ? 0 : 4);
        this.f10741a.setVisibility(z10 ? 8 : 0);
        if (isChecked()) {
            C1203r.m6606m(this.f10743c, false);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f10741a.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setTag(int i10, Object obj) {
        this.f10741a.setTag(i10, obj);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        this.f10741a.toggle();
    }

    public ChipTextInputComboView(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Chip chip = (Chip) layoutInflaterFrom.inflate(C6839h.f26484j, (ViewGroup) this, false);
        this.f10741a = chip;
        chip.setAccessibilityClassName("android.view.View");
        TextInputLayout textInputLayout = (TextInputLayout) layoutInflaterFrom.inflate(C6839h.f26485k, (ViewGroup) this, false);
        this.f10742b = textInputLayout;
        EditText editText = textInputLayout.getEditText();
        this.f10743c = editText;
        editText.setVisibility(4);
        C2732b c2732b = new C2732b();
        this.f10744d = c2732b;
        editText.addTextChangedListener(c2732b);
        m13630d();
        addView(chip);
        addView(textInputLayout);
        this.f10745e = (TextView) findViewById(C6837f.f26461p);
        editText.setId(C0400o0.m2278k());
        C0400o0.m2309z0(this.f10745e, editText.getId());
        editText.setSaveEnabled(false);
        editText.setLongClickable(false);
    }
}
