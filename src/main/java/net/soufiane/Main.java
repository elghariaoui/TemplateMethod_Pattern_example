package net.soufiane;

import net.soufiane.templates.SpainTemplateImpl;
import net.soufiane.templates.Template;
import net.soufiane.templates.MoroccoTemplateImpl;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Template template = new MoroccoTemplateImpl();
        System.out.println(template.perfom(2,5));

        template = new SpainTemplateImpl();
        System.out.println(template.perfom(2,5));
    }
}