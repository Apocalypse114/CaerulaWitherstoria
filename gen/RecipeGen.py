import json

type_shaped = "minecraft:crafting_shaped"
type_shapeless = "minecraft:crafting_shapeless"
categories = ["misc", "building", "redstone", "equipment"]

def main():
    fast_alpha_badge(ca_name("chitin_bow"), "treaty_diamond", "typhoeus")
    fast_upgrade_badge("typhoeus")
    return 0

def fast_nine_to_one_compression(nine:str, one:str):
    (shaped().with_pattern(['aaa', 'aaa', 'aaa'])
               .put_key('a', nine)
               .set_result(one).build(remove_namespace(nine)+"_to_"+remove_namespace(one)))
    (shapeless().put_item_ingredient(one)
               .set_result(nine, 9).build(remove_namespace(one)+"_to_"+remove_namespace(nine)))
def fast_alpha_badge(weapon:str, treaty:str, personnel:str):
    (shaped().with_pattern(["rsr",
                            "aba",
                            "rtr"])
     .put_key('r', ca_name("redstone_ingot"))
     .put_partial_nbt('b', mod_name("alpha_badge_blank"), "glow", True)
     .put_key('a', ca_name("heteropic_piece"))
     .put_key('t', ca_name(treaty))
     .put_key('s', weapon)
     .set_result(mod_name(personnel+"_alpha_badge"))
     .build(personnel+"_alpha_badge"))
def fast_upgrade_badge(personnel:str):
    (smithing()
     .with_template(ca_name("inquisition_template"))
     .with_item(mod_name(personnel+"_alpha_badge"))
     .with_nbt_material(mod_name("alpha_badge_upgrade"), "glow", True)
     .set_result(mod_name(personnel+"_alpha_badge_2"))
     .build(personnel+"_alpha_badge_2")
    )

def shaped(): return CrafterRecipeBuilder().shaped()
def shapeless(): return CrafterRecipeBuilder().shapeless()
def smithing(): return SmithingRecipeBuilder()

def remove_namespace(full: str):
    index = full.find(':')
    return full[index+1:]
def mod_name(name: str): return "caerula_witherstoria:"+name
def vanilla_name(name: str): return "minecraft:"+name
def ca_name(name: str): return "caerula_arbor:"+name
def forge_name(name: str): return "forge:"+name

def partial_nbt(value:str, nbt_key:str, nbt_value):
    return {
        "type": "forge:partial_nbt",
        "item": value,
        "nbt": {
            nbt_key: nbt_value
        }
    }

class CrafterRecipeBuilder:
    def __init__(self):
        self.type = type_shaped
        self.category = 0
        self.pattern = []
        self.key = {}
        self.ingredients = []
        self.result = ""
        self.result_count = 1
    def shaped(self):
        self.type = type_shaped
        return self
    def shapeless(self):
        self.type = type_shapeless
        return self
    def with_category(self, index: int):
        self.category = index
        return self
    def with_pattern(self, lst: list[str]):
        if self.type == type_shaped:
            self.pattern = lst
        else: print("shapeless recipe should use 'ingredients' entry!")
        return self
    def put_key(self, pPattern: str, value:str):
        if self.type == type_shaped:
            self.key[pPattern] = {
                "item": value
            }
        else: print("shapeless recipe should use 'ingredients' entry!")
        return self
    def put_tag_key(self, pPattern: str, value:str):
        if self.type == type_shaped:
            self.key[pPattern] = {
                "tag": value
            }
        else: print("shapeless recipe should use 'ingredients' entry!")
        return self
    def put_partial_nbt(self, pPattern:str, value:str, nbt_key:str, nbt_value):
        if self.type == type_shaped:
            self.key[pPattern] = partial_nbt(value, nbt_key, nbt_value)
        else:
            self.ingredients.append(partial_nbt(value, nbt_key, nbt_value))
        return self
    def put_nbt(self, pPattern: str, nbt):
        if self.type == type_shaped:
            self.key[pPattern] = nbt
        else:
            self.ingredients.append(nbt)
        return self
    def put_item_ingredients(self, name, count):
        for i in range(count): self.put_item_ingredient(name)
        return self
    def put_tag_ingredients(self, tag, count):
        for i in range(count): self.put_tag_ingredient(tag)
        return self
    def put_item_ingredient(self, name: str):
        if self.type == type_shapeless:
            self.ingredients.append({
                "item": name
            })
        else: print("shaped recipe should use 'pattern' and 'key' entry!")
        return self
    def put_tag_ingredient(self, name: str):
        if self.type == type_shapeless:
            self.ingredients.append({
                "tag": name
            })
        else: print("shaped recipe should use 'pattern' and 'key' entry!")
        return self
    def set_result(self, name: str, count = 1):
        self.result = name
        self.result_count = count
        return self
    def build(self, file:str) -> dict:
        content: dict[str, str|dict|list] = {
            "type": self.type,
            "category": categories[self.category],
            "result": {
                "item": self.result,
                "count": self.result_count
            }
        }
        if self.type == type_shaped:
            content["pattern"] = self.pattern
            content["key"] = self.key
        else:
            content["ingredients"] = self.ingredients
        with open(file+".json", "w") as f:
            json.dump(content, f, ensure_ascii=False, indent=2)
        print("preview <"+file+">")
        print(content)
        return content
    
class SmithingRecipeBuilder:
    def __init__(self):
        self.template = {}
        self.item = {}
        self.material = {}
        self.result = {}
    def with_template(self, name: str):
        self.template = {
            "item": name
        }
        return self
    def with_item(self, name: str):
        self.item = {
            "item": name
        }
        return self
    def with_material(self, name: str):
        self.material = {
            "item": name
        }
        return self
    def with_nbt_material(self, name: str, nbt_key:str, nbt_value):
        self.material = partial_nbt(name, nbt_key, nbt_value)
        return self
    def set_result(self, name: str):
        self.result = {
            "item": name
        }
        return self
    def build(self, file:str) -> dict:
        content: dict[str, str|dict|list] = {
            "type": "minecraft:smithing_transform",
            "template": self.template,
            "base": self.item,
            "addition": self.material,
            "result": self.result
        }
        with open(file+".json", "w") as f:
            json.dump(content, f, ensure_ascii=False, indent=2)
        print("preview <"+file+">")
        print(content)
        return content

if __name__ == "__main__":
    main()