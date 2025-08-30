// priority: 0

// Visit the wiki for more info - https://kubejs.com/

console.info('Hello, World! (Loaded server scripts)')

ServerEvents.recipes(event => {


  event.shaped(
    Item.of('minecraft:stone', 3), // arg 1: output
    [
      'A B',
      ' C ', // arg 2: the shape (array of strings)
      'B A'
    ],
    {
      A: 'minecraft:andesite',
      B: 'minecraft:diorite',  //arg 3: the mapping object
      C: 'minecraft:granite'
    }
  )


  event.shaped(Item.of('minecraft:stone', 3), ['A B',' C ','B A'], {
      A: 'minecraft:andesite',
      B: 'minecraft:diorite',
      C: 'minecraft:granite'
    }
  )

  console.log('Hello! The recipe event has fired!')
})
