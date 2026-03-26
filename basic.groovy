import groovy.transform.Field;

class Basic {
    def list = []

    def add(id) {
        list.add(id)
    }

    def getList() {
        list
    }
}

@Field Basic b = new Basic();

b.add 'abc'
b.add 'def'
b.add 'ghi'

println b.getList()

n = 3
println n * n

def input = { n -> n * n }

println input(n)