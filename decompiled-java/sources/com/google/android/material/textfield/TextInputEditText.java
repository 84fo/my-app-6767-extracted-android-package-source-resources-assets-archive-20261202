package com.google.android.material.textfield;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.annotation.NonNull;
import bd.C1193h;
import bd.C1200o;
import com.github.luben.zstd.BuildConfig;
import p217jc.C6833b;
import p217jc.C6841j;
import p217jc.C6842k;
import p333od.C9636a;
import p371q.C10180l;

/* JADX INFO: loaded from: classes2.dex */
public class TextInputEditText extends C10180l {

    /* JADX INFO: renamed from: g */
    public final Rect f10622g;

    /* JADX INFO: renamed from: h */
    public boolean f10623h;

    public TextInputEditText(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C6833b.f26325p);
    }

    private CharSequence getHintFromLayout() {
        TextInputLayout textInputLayout = getTextInputLayout();
        if (textInputLayout != null) {
            return textInputLayout.getHint();
        }
        return null;
    }

    private TextInputLayout getTextInputLayout() {
        for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m13456e(TextInputLayout textInputLayout) {
        return textInputLayout != null && this.f10623h;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(Rect rect) {
        super.getFocusedRect(rect);
        TextInputLayout textInputLayout = getTextInputLayout();
        if (!m13456e(textInputLayout) || rect == null) {
            return;
        }
        textInputLayout.getFocusedRect(this.f10622g);
        rect.bottom = this.f10622g.bottom;
    }

    @Override // android.view.View
    public boolean getGlobalVisibleRect(Rect rect, Point point) {
        TextInputLayout textInputLayout = getTextInputLayout();
        if (!m13456e(textInputLayout)) {
            return super.getGlobalVisibleRect(rect, point);
        }
        boolean globalVisibleRect = textInputLayout.getGlobalVisibleRect(rect, point);
        if (globalVisibleRect && point != null) {
            point.offset(-getScrollX(), -getScrollY());
        }
        return globalVisibleRect;
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout textInputLayout = getTextInputLayout();
        return (textInputLayout == null || !textInputLayout.m13485R()) ? super.getHint() : textInputLayout.getHint();
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout textInputLayout = getTextInputLayout();
        if (textInputLayout != null && textInputLayout.m13485R() && super.getHint() == null && C1193h.m6549b()) {
            setHint(BuildConfig.FLAVOR);
        }
    }

    @Override // p371q.C10180l, android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(@NonNull EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (inputConnectionOnCreateInputConnection != null && editorInfo.hintText == null) {
            editorInfo.hintText = getHintFromLayout();
        }
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        getTextInputLayout();
    }

    @Override // android.view.View
    public boolean requestRectangleOnScreen(Rect rect) {
        TextInputLayout textInputLayout = getTextInputLayout();
        if (!m13456e(textInputLayout) || rect == null) {
            return super.requestRectangleOnScreen(rect);
        }
        this.f10622g.set(rect.left, rect.top, rect.right, rect.bottom + (textInputLayout.getHeight() - getHeight()));
        return super.requestRectangleOnScreen(this.f10622g);
    }

    public void setTextInputLayoutFocusedRectEnabled(boolean z10) {
        this.f10623h = z10;
    }

    public TextInputEditText(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(C9636a.m38607c(context, attributeSet, i10, 0), attributeSet, i10);
        this.f10622g = new Rect();
        TypedArray typedArrayM6584i = C1200o.m6584i(context, attributeSet, C6842k.f26966t6, i10, C6841j.f26533i, new int[0]);
        setTextInputLayoutFocusedRectEnabled(typedArrayM6584i.getBoolean(C6842k.f26975u6, false));
        typedArrayM6584i.recycle();
    }
}
