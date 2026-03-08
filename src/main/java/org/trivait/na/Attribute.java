package org.trivait.na;

import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.Text;

public class Attribute {
    private Text name;
    private Text desc;
    private RegistryEntry<EntityAttribute> attribute;
    private double defaultValue;
    private String commandName;
    private boolean changed;

    public Attribute(Text name, Text desc, RegistryEntry<EntityAttribute> attribute, double defaultValue, String commandName) {
        this.name = name;
        this.desc = desc;
        this.attribute = attribute;
        this.defaultValue = defaultValue;
        this.commandName = commandName;
        this.changed = false;
    }

    public Text getName() {
        return name;
    }

    public Text getDesc() {
        return desc;
    }

    public RegistryEntry<EntityAttribute> getAttribute() {
        return attribute;
    }

    public double getDefaultValue() {
        return defaultValue;
    }

    public String getCommandName() {
        return commandName;
    }

    public boolean isChanged() {
        return changed;
    }

    public void setChanged(boolean changed) {
        this.changed = changed;
    }
}
