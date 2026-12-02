package p065d3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.icu.text.DecimalFormatSymbols;
import android.os.Build;
import android.text.Editable;
import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import p520w2.C12412e;
import p549x2.C12778g;

/* JADX INFO: renamed from: d3.i */
/* JADX INFO: loaded from: classes.dex */
public final class C3552i {

    /* JADX INFO: renamed from: d3.i$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static int m18853a(TextView textView) {
            return textView.getBreakStrategy();
        }

        /* JADX INFO: renamed from: b */
        public static int m18854b(TextView textView) {
            return textView.getHyphenationFrequency();
        }

        /* JADX INFO: renamed from: c */
        public static void m18855c(TextView textView, int i10) {
            textView.setBreakStrategy(i10);
        }

        /* JADX INFO: renamed from: d */
        public static void m18856d(TextView textView, ColorStateList colorStateList) {
            textView.setCompoundDrawableTintList(colorStateList);
        }

        /* JADX INFO: renamed from: e */
        public static void m18857e(TextView textView, PorterDuff.Mode mode) {
            textView.setCompoundDrawableTintMode(mode);
        }

        /* JADX INFO: renamed from: f */
        public static void m18858f(TextView textView, int i10) {
            textView.setHyphenationFrequency(i10);
        }
    }

    /* JADX INFO: renamed from: d3.i$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static DecimalFormatSymbols m18859a(Locale locale) {
            return DecimalFormatSymbols.getInstance(locale);
        }
    }

    /* JADX INFO: renamed from: d3.i$c */
    public static class c {
        /* JADX INFO: renamed from: a */
        public static int m18860a(TextView textView) {
            return textView.getAutoSizeMinTextSize();
        }

        /* JADX INFO: renamed from: b */
        public static int m18861b(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        /* JADX INFO: renamed from: c */
        public static int m18862c(TextView textView) {
            return textView.getAutoSizeTextType();
        }

        /* JADX INFO: renamed from: d */
        public static void m18863d(TextView textView, int i10, int i11, int i12, int i13) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
        }
    }

    /* JADX INFO: renamed from: d3.i$d */
    public static class d {
        /* JADX INFO: renamed from: a */
        public static CharSequence m18864a(PrecomputedText precomputedText) {
            return precomputedText;
        }

        /* JADX INFO: renamed from: b */
        public static String[] m18865b(DecimalFormatSymbols decimalFormatSymbols) {
            return decimalFormatSymbols.getDigitStrings();
        }

        /* JADX INFO: renamed from: c */
        public static PrecomputedText.Params m18866c(TextView textView) {
            return textView.getTextMetricsParams();
        }

        /* JADX INFO: renamed from: d */
        public static void m18867d(TextView textView, int i10) {
            textView.setFirstBaselineToTopHeight(i10);
        }
    }

    /* JADX INFO: renamed from: d3.i$e */
    public static class e {
        /* JADX INFO: renamed from: a */
        public static void m18868a(TextView textView, int i10, float f10) {
            textView.setLineHeight(i10, f10);
        }
    }

    /* JADX INFO: renamed from: d3.i$f */
    public static class f implements ActionMode.Callback {

        /* JADX INFO: renamed from: a */
        public final ActionMode.Callback f15337a;

        /* JADX INFO: renamed from: b */
        public final TextView f15338b;

        /* JADX INFO: renamed from: c */
        public Class<?> f15339c;

        /* JADX INFO: renamed from: d */
        public Method f15340d;

        /* JADX INFO: renamed from: e */
        public boolean f15341e;

        /* JADX INFO: renamed from: f */
        public boolean f15342f = false;

        public f(ActionMode.Callback callback, TextView textView) {
            this.f15337a = callback;
            this.f15338b = textView;
        }

        /* JADX INFO: renamed from: a */
        public final Intent m18869a() {
            return new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain");
        }

        /* JADX INFO: renamed from: b */
        public final Intent m18870b(ResolveInfo resolveInfo, TextView textView) {
            Intent intentPutExtra = m18869a().putExtra("android.intent.extra.PROCESS_TEXT_READONLY", !m18873e(textView));
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            return intentPutExtra.setClassName(activityInfo.packageName, activityInfo.name);
        }

        /* JADX INFO: renamed from: c */
        public final List<ResolveInfo> m18871c(Context context, PackageManager packageManager) {
            ArrayList arrayList = new ArrayList();
            if (context instanceof Activity) {
                for (ResolveInfo resolveInfo : packageManager.queryIntentActivities(m18869a(), 0)) {
                    if (m18874f(resolveInfo, context)) {
                        arrayList.add(resolveInfo);
                    }
                }
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: d */
        public ActionMode.Callback m18872d() {
            return this.f15337a;
        }

        /* JADX INFO: renamed from: e */
        public final boolean m18873e(TextView textView) {
            return (textView instanceof Editable) && textView.onCheckIsTextEditor() && textView.isEnabled();
        }

        /* JADX INFO: renamed from: f */
        public final boolean m18874f(ResolveInfo resolveInfo, Context context) {
            if (context.getPackageName().equals(resolveInfo.activityInfo.packageName)) {
                return true;
            }
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            if (!activityInfo.exported) {
                return false;
            }
            String str = activityInfo.permission;
            return str == null || context.checkSelfPermission(str) == 0;
        }

        /* JADX INFO: renamed from: g */
        public final void m18875g(Menu menu) {
            Context context = this.f15338b.getContext();
            PackageManager packageManager = context.getPackageManager();
            boolean z10 = this.f15342f;
            Class cls = Integer.TYPE;
            if (!z10) {
                this.f15342f = true;
                try {
                    Class<?> cls2 = Class.forName("com.android.internal.view.menu.MenuBuilder");
                    this.f15339c = cls2;
                    this.f15340d = cls2.getDeclaredMethod("removeItemAt", cls);
                    this.f15341e = true;
                } catch (ClassNotFoundException | NoSuchMethodException unused) {
                    this.f15339c = null;
                    this.f15340d = null;
                    this.f15341e = false;
                }
            }
            try {
                Method declaredMethod = (this.f15341e && this.f15339c.isInstance(menu)) ? this.f15340d : menu.getClass().getDeclaredMethod("removeItemAt", cls);
                for (int size = menu.size() - 1; size >= 0; size--) {
                    MenuItem item = menu.getItem(size);
                    if (item.getIntent() != null && "android.intent.action.PROCESS_TEXT".equals(item.getIntent().getAction())) {
                        declaredMethod.invoke(menu, Integer.valueOf(size));
                    }
                }
                List<ResolveInfo> listM18871c = m18871c(context, packageManager);
                for (int i10 = 0; i10 < listM18871c.size(); i10++) {
                    ResolveInfo resolveInfo = listM18871c.get(i10);
                    menu.add(0, 0, i10 + 100, resolveInfo.loadLabel(packageManager)).setIntent(m18870b(resolveInfo, this.f15338b)).setShowAsAction(1);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
            }
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            return this.f15337a.onActionItemClicked(actionMode, menuItem);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            return this.f15337a.onCreateActionMode(actionMode, menu);
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
            this.f15337a.onDestroyActionMode(actionMode);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            m18875g(menu);
            return this.f15337a.onPrepareActionMode(actionMode, menu);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static int m18831a(TextView textView) {
        if (Build.VERSION.SDK_INT >= 27) {
            return c.m18860a(textView);
        }
        if (textView instanceof InterfaceC3545b) {
            return ((InterfaceC3545b) textView).getAutoSizeMinTextSize();
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static int m18832b(TextView textView) {
        if (Build.VERSION.SDK_INT >= 27) {
            return c.m18861b(textView);
        }
        if (textView instanceof InterfaceC3545b) {
            return ((InterfaceC3545b) textView).getAutoSizeStepGranularity();
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static int m18833c(TextView textView) {
        if (Build.VERSION.SDK_INT >= 27) {
            return c.m18862c(textView);
        }
        if (textView instanceof InterfaceC3545b) {
            return ((InterfaceC3545b) textView).getAutoSizeTextType();
        }
        return 0;
    }

    @Deprecated
    /* JADX INFO: renamed from: d */
    public static Drawable[] m18834d(TextView textView) {
        return textView.getCompoundDrawablesRelative();
    }

    /* JADX INFO: renamed from: e */
    public static int m18835e(TextView textView) {
        return textView.getPaddingTop() - textView.getPaint().getFontMetricsInt().top;
    }

    /* JADX INFO: renamed from: f */
    public static int m18836f(TextView textView) {
        return textView.getPaddingBottom() + textView.getPaint().getFontMetricsInt().bottom;
    }

    /* JADX INFO: renamed from: g */
    public static int m18837g(TextDirectionHeuristic textDirectionHeuristic) {
        TextDirectionHeuristic textDirectionHeuristic2;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        if (textDirectionHeuristic == textDirectionHeuristic3 || textDirectionHeuristic == (textDirectionHeuristic2 = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            return 1;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.ANYRTL_LTR) {
            return 2;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.LTR) {
            return 3;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.RTL) {
            return 4;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.LOCALE) {
            return 5;
        }
        if (textDirectionHeuristic == textDirectionHeuristic2) {
            return 6;
        }
        return textDirectionHeuristic == textDirectionHeuristic3 ? 7 : 1;
    }

    /* JADX INFO: renamed from: h */
    public static TextDirectionHeuristic m18838h(TextView textView) {
        if (textView.getTransformationMethod() instanceof PasswordTransformationMethod) {
            return TextDirectionHeuristics.LTR;
        }
        if (Build.VERSION.SDK_INT >= 28 && (textView.getInputType() & 15) == 3) {
            byte directionality = Character.getDirectionality(d.m18865b(b.m18859a(textView.getTextLocale()))[0].codePointAt(0));
            return (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
        }
        boolean z10 = textView.getLayoutDirection() == 1;
        switch (textView.getTextDirection()) {
            case 2:
                return TextDirectionHeuristics.ANYRTL_LTR;
            case 3:
                return TextDirectionHeuristics.LTR;
            case 4:
                return TextDirectionHeuristics.RTL;
            case 5:
                return TextDirectionHeuristics.LOCALE;
            case 6:
                return TextDirectionHeuristics.FIRSTSTRONG_LTR;
            case 7:
                return TextDirectionHeuristics.FIRSTSTRONG_RTL;
            default:
                return z10 ? TextDirectionHeuristics.FIRSTSTRONG_RTL : TextDirectionHeuristics.FIRSTSTRONG_LTR;
        }
    }

    /* JADX INFO: renamed from: i */
    public static C12412e.a m18839i(TextView textView) {
        if (Build.VERSION.SDK_INT >= 28) {
            return new C12412e.a(d.m18866c(textView));
        }
        C12412e.a.C14270a c14270a = new C12412e.a.C14270a(new TextPaint(textView.getPaint()));
        c14270a.m47956b(a.m18853a(textView));
        c14270a.m47957c(a.m18854b(textView));
        c14270a.m47958d(m18838h(textView));
        return c14270a.m47955a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public static void m18840j(TextView textView, int i10, int i11, int i12, int i13) {
        if (Build.VERSION.SDK_INT >= 27) {
            c.m18863d(textView, i10, i11, i12, i13);
        } else if (textView instanceof InterfaceC3545b) {
            ((InterfaceC3545b) textView).setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m18841k(TextView textView, ColorStateList colorStateList) {
        C12778g.m48587g(textView);
        a.m18856d(textView, colorStateList);
    }

    /* JADX INFO: renamed from: l */
    public static void m18842l(TextView textView, PorterDuff.Mode mode) {
        C12778g.m48587g(textView);
        a.m18857e(textView, mode);
    }

    @Deprecated
    /* JADX INFO: renamed from: m */
    public static void m18843m(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        textView.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    /* JADX INFO: renamed from: n */
    public static void m18844n(TextView textView, int i10) {
        C12778g.m48584d(i10);
        if (Build.VERSION.SDK_INT >= 28) {
            d.m18867d(textView, i10);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i11 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i10 > Math.abs(i11)) {
            textView.setPadding(textView.getPaddingLeft(), i10 + i11, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m18845o(TextView textView, int i10) {
        C12778g.m48584d(i10);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i11 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i10 > Math.abs(i11)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i10 - i11);
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m18846p(TextView textView, int i10) {
        C12778g.m48584d(i10);
        int fontMetricsInt = textView.getPaint().getFontMetricsInt(null);
        if (i10 != fontMetricsInt) {
            textView.setLineSpacing(i10 - fontMetricsInt, 1.0f);
        }
    }

    /* JADX INFO: renamed from: q */
    public static void m18847q(TextView textView, int i10, float f10) {
        if (Build.VERSION.SDK_INT >= 34) {
            e.m18868a(textView, i10, f10);
        } else {
            m18846p(textView, Math.round(TypedValue.applyDimension(i10, f10, textView.getResources().getDisplayMetrics())));
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m18848r(TextView textView, C12412e c12412e) {
        if (Build.VERSION.SDK_INT >= 29) {
            textView.setText(d.m18864a(c12412e.m47949b()));
        } else {
            if (!m18839i(textView).m47950a(c12412e.m47948a())) {
                throw new IllegalArgumentException("Given text can not be applied to TextView.");
            }
            textView.setText(c12412e);
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m18849s(TextView textView, int i10) {
        textView.setTextAppearance(i10);
    }

    /* JADX INFO: renamed from: t */
    public static void m18850t(TextView textView, C12412e.a aVar) {
        textView.setTextDirection(m18837g(aVar.m47953d()));
        textView.getPaint().set(aVar.m47954e());
        a.m18855c(textView, aVar.m47951b());
        a.m18858f(textView, aVar.m47952c());
    }

    /* JADX INFO: renamed from: u */
    public static ActionMode.Callback m18851u(ActionMode.Callback callback) {
        return callback instanceof f ? ((f) callback).m18872d() : callback;
    }

    /* JADX INFO: renamed from: v */
    public static ActionMode.Callback m18852v(TextView textView, ActionMode.Callback callback) {
        return (Build.VERSION.SDK_INT > 27 || (callback instanceof f) || callback == null) ? callback : new f(callback, textView);
    }
}
