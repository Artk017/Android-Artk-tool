package com.luckyzyx.luckytool.hook.scopes.systemui;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import com.highcapable.kavaref.KavaRef;
import com.highcapable.kavaref.condition.MethodCondition;
import com.highcapable.kavaref.condition.base.ExecutableCondition;
import com.highcapable.kavaref.condition.base.MemberCondition;
import com.highcapable.kavaref.resolver.MethodResolver;
import com.highcapable.yukihookapi.extension.kavaref.JavaClassUtils;
import com.highcapable.yukihookapi.extension.kavaref.MemberResolverUtils;
import com.highcapable.yukihookapi.hook.core.YukiHookCreator;
import com.highcapable.yukihookapi.hook.entity.YukiBaseHooker;
import com.highcapable.yukihookapi.hook.log.YLog;
import com.highcapable.yukihookapi.hook.param.HookParam;
import com.highcapable.yukihookapi.hook.param.PackageParam;
import com.highcapable.yukihookapi.hook.xposed.channel.YukiHookDataChannel;
import com.highcapable.yukihookapi.hook.xposed.channel.priority.ChannelPriority;
import com.luckyzyx.luckytool.utils.FuncUtilsKt;
import com.luckyzyx.luckytool.utils.SPUtilsKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: EnableControlCenterProgressPercentDisplay.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016Ê\u0001\f\b\u0007\u0012\b\b\b\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0006"}, d2 = {"Lcom/luckyzyx/luckytool/hook/scopes/systemui/EnableControlCenterProgressPercentDisplay;", "Lcom/highcapable/yukihookapi/hook/entity/YukiBaseHooker;", "<init>", "()V", "onHook", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", ExecutableCondition.PARAMETERS}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class EnableControlCenterProgressPercentDisplay extends YukiBaseHooker {
    public static final int $stable = 0;
    public static final EnableControlCenterProgressPercentDisplay INSTANCE = new EnableControlCenterProgressPercentDisplay();

    private EnableControlCenterProgressPercentDisplay() {
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.String] */
    @Override // com.highcapable.yukihookapi.hook.entity.YukiBaseHooker
    public void onHook() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = preferences(SPUtilsKt.ModulePrefs).getString("custom_control_center_progress_percent_color", "#FFFFFFFF");
        YukiHookDataChannel.Namespace.wait$default(getDataChannel(), "custom_control_center_progress_percent_color", (ChannelPriority) null, new Function1() { // from class: com.luckyzyx.luckytool.hook.scopes.systemui.EnableControlCenterProgressPercentDisplay$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EnableControlCenterProgressPercentDisplay.onHook$lambda$0(objectRef, (String) obj);
            }
        }, 2, (Object) null);
        final KavaRef.MemberScope memberScopeResolveClass = KavaRef.INSTANCE.resolveClass(JavaClassUtils.toClass$default((PackageParam) this, "com.oplus.systemui.qs.base.seek.OplusQsVerticalSeekBar", (ClassLoader) null, false, 6, (Object) null));
        EnableControlCenterProgressPercentDisplay enableControlCenterProgressPercentDisplay = INSTANCE;
        MethodCondition methodConditionMethod = memberScopeResolveClass.method();
        methodConditionMethod.setName("onDraw");
        methodConditionMethod.parameters(Reflection.getOrCreateKotlinClass(Canvas.class));
        MemberResolverUtils.hook$default(enableControlCenterProgressPercentDisplay, (MethodResolver) CollectionsKt.first(MemberCondition.build$default(methodConditionMethod, null, 1, null)), null, new Function1() { // from class: com.luckyzyx.luckytool.hook.scopes.systemui.EnableControlCenterProgressPercentDisplay$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EnableControlCenterProgressPercentDisplay.onHook$lambda$1$1(memberScopeResolveClass, objectRef, (YukiHookCreator.ClassicMemberHooker) obj);
            }
        }, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final Unit onHook$lambda$0(Ref.ObjectRef objectRef, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        objectRef.element = it;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onHook$lambda$1$1(final KavaRef.MemberScope memberScope, final Ref.ObjectRef objectRef, YukiHookCreator.ClassicMemberHooker hook) {
        Intrinsics.checkNotNullParameter(hook, "$this$hook");
        hook.after(new Function1() { // from class: com.luckyzyx.luckytool.hook.scopes.systemui.EnableControlCenterProgressPercentDisplay$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EnableControlCenterProgressPercentDisplay.onHook$lambda$1$1$0(memberScope, objectRef, (HookParam) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit onHook$lambda$1$1$0(KavaRef.MemberScope memberScope, Ref.ObjectRef objectRef, HookParam after) {
        Object objM14617constructorimpl;
        Intrinsics.checkNotNullParameter(after, "$this$after");
        Object hookInvocation = after.getInstance();
        if (hookInvocation != null) {
            View view = (View) hookInvocation;
            Canvas canvas = (Canvas) after.firstArg().getTyped();
            if (canvas == null) {
                return Unit.INSTANCE;
            }
            MemberCondition.Configuration.Optional optional = memberScope.getConfiguration().getOptional();
            if (optional == MemberCondition.Configuration.Optional.NO) {
                memberScope.optional(true);
            }
            MethodCondition methodConditionMethod = memberScope.method();
            methodConditionMethod.setName("getProgress");
            methodConditionMethod.superclass();
            MethodResolver methodResolver = (MethodResolver) CollectionsKt.firstOrNull(MemberCondition.build$default(methodConditionMethod, null, 1, null));
            memberScope.getConfiguration().setOptional(optional);
            if (methodResolver == null) {
                YLog.error$default(YLog.INSTANCE, "EnableControlCenterProgressPercentDisplay getProgress not found", null, null, null, 14, null);
                return Unit.INSTANCE;
            }
            Integer num = (Integer) methodResolver.of(after.getInstance()).invokeTyped(new Object[0]);
            if (num == null) {
                return Unit.INSTANCE;
            }
            int iIntValue = num.intValue();
            MemberCondition.Configuration.Optional optional2 = memberScope.getConfiguration().getOptional();
            if (optional2 == MemberCondition.Configuration.Optional.NO) {
                memberScope.optional(true);
            }
            MethodCondition methodConditionMethod2 = memberScope.method();
            methodConditionMethod2.setName("getMax");
            methodConditionMethod2.superclass();
            MethodResolver methodResolver2 = (MethodResolver) CollectionsKt.firstOrNull(MemberCondition.build$default(methodConditionMethod2, null, 1, null));
            memberScope.getConfiguration().setOptional(optional2);
            if (methodResolver2 == null) {
                YLog.error$default(YLog.INSTANCE, "EnableControlCenterProgressPercentDisplay getMax not found", null, null, null, 14, null);
                return Unit.INSTANCE;
            }
            Integer num2 = (Integer) methodResolver2.of(after.getInstance()).invokeTyped(new Object[0]);
            if (num2 == null) {
                return Unit.INSTANCE;
            }
            int iIntValue2 = num2.intValue();
            if (iIntValue2 <= 0) {
                return Unit.INSTANCE;
            }
            MemberCondition.Configuration.Optional optional3 = memberScope.getConfiguration().getOptional();
            if (optional3 == MemberCondition.Configuration.Optional.NO) {
                memberScope.optional(true);
            }
            MethodCondition methodConditionMethod3 = memberScope.method();
            methodConditionMethod3.setName("getWidth");
            methodConditionMethod3.superclass();
            MethodResolver methodResolver3 = (MethodResolver) CollectionsKt.firstOrNull(MemberCondition.build$default(methodConditionMethod3, null, 1, null));
            memberScope.getConfiguration().setOptional(optional3);
            if (methodResolver3 == null) {
                YLog.error$default(YLog.INSTANCE, "EnableControlCenterProgressPercentDisplay getWidth not found", null, null, null, 14, null);
                return Unit.INSTANCE;
            }
            Integer num3 = (Integer) methodResolver3.of(after.getInstance()).invokeTyped(new Object[0]);
            if (num3 == null) {
                return Unit.INSTANCE;
            }
            int iIntValue3 = num3.intValue();
            MemberCondition.Configuration.Optional optional4 = memberScope.getConfiguration().getOptional();
            if (optional4 == MemberCondition.Configuration.Optional.NO) {
                memberScope.optional(true);
            }
            MethodCondition methodConditionMethod4 = memberScope.method();
            methodConditionMethod4.setName("getHeight");
            methodConditionMethod4.superclass();
            MethodResolver methodResolver4 = (MethodResolver) CollectionsKt.firstOrNull(MemberCondition.build$default(methodConditionMethod4, null, 1, null));
            memberScope.getConfiguration().setOptional(optional4);
            if (methodResolver4 == null) {
                YLog.error$default(YLog.INSTANCE, "EnableControlCenterProgressPercentDisplay getHeight not found", null, null, null, 14, null);
                return Unit.INSTANCE;
            }
            Integer num4 = (Integer) methodResolver4.of(after.getInstance()).invokeTyped(new Object[0]);
            if (num4 == null) {
                return Unit.INSTANCE;
            }
            int iIntValue4 = num4.intValue();
            if (iIntValue3 <= 0 || iIntValue4 <= 0) {
                return Unit.INSTANCE;
            }
            int i = (iIntValue * 100) / iIntValue2;
            TextPaint textPaint = new TextPaint();
            textPaint.setAntiAlias(true);
            try {
                Result.Companion companion = Result.INSTANCE;
                objM14617constructorimpl = Result.m14617constructorimpl(Integer.valueOf(Color.parseColor((String) objectRef.element)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM14617constructorimpl = Result.m14617constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM14620exceptionOrNullimpl = Result.m14620exceptionOrNullimpl(objM14617constructorimpl);
            if (thM14620exceptionOrNullimpl != null) {
                YLog.error$default(YLog.INSTANCE, "EnableControlCenterProgressPercentDisplay invalid color: " + objectRef.element, thM14620exceptionOrNullimpl, null, null, 12, null);
            }
            Integer num5 = (Integer) (Result.m14623isFailureimpl(objM14617constructorimpl) ? null : objM14617constructorimpl);
            if (num5 == null) {
                return Unit.INSTANCE;
            }
            textPaint.setColor(num5.intValue());
            textPaint.setTextSize(FuncUtilsKt.getDp(12.0f));
            textPaint.setTextAlign(Paint.Align.CENTER);
            textPaint.setTypeface(Typeface.DEFAULT_BOLD);
            float f = iIntValue3 / 2.0f;
            float textSize = (iIntValue4 * 0.25f) - (view.getResources().getDisplayMetrics().density * 10.0f);
            if (textSize < textPaint.getTextSize()) {
                textSize = textPaint.getTextSize();
            }
            canvas.drawText(i + "%", f, textSize, textPaint);
            return Unit.INSTANCE;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.View");
    }
}
